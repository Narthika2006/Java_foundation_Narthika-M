use agritech;

desc user;
INSERT INTO user (id, username, password, role) VALUES
(1, 'Nar', 'nar@123', 'Farmer'),
(2, 'Rav', 'rav@123', 'Farmer'),
(3, 'agronomist1', 'pass123', 'Agronomist'),
(4, 'agronomist2', 'pass123', 'Agronomist'),
(5, 'Arun', 'arun@123', 'Buyer'),
(6, 'mohan', 'mohan@123', 'Buyer');
desc farmer;
INSERT INTO farmer (id, name, user_id) VALUES
(1, 'Narthika', 1),
(2, 'Ravena', 2);

INSERT INTO Agronomist (id, name, Specialization, user_id) VALUES
(1, 'Karthik', 'Soil Science', 3),
(2, 'Priya', 'Crop Protection', 4);
desc Buyer;
INSERT INTO Buyer (id, name, buyer_type, user_id) VALUES
(1, 'Arun stores', 'Wholesale', 5),
(2, 'Mohan super market', 'Retail', 6);

desc plot;
INSERT INTO plot
(id, plot_name, soil_type, Irrigation_type, farmer_id, location)
VALUES
(1, 'North Field', 'Red Soil', 'Drip', 1, 101),
(2, 'South Field', 'Black Soil', 'Sprinkler', 2, 102);

desc crop;
INSERT INTO Crop (id, name) VALUES
(1, 'Rice'),
(2, 'Wheat');

INSERT INTO input
(id, input_name, input_category, input_used, amount_spent)
VALUES
(1, 'Urea', 'Fertilizer', 50, 2500),
(2, 'Neem Oil', 'Pesticide', 10, 1200);
-- Error Code: 1452. Cannot add or update a child row: a foreign key constraint fails (`agritech`.`crop_cycle_input`, 
-- CONSTRAINT `fk_cci_crop_cycle` FOREIGN KEY (`crop_cycle_id`) REFERENCES `crop_cycle` (`id`))

alter table crop_cycle_input drop foreign key `fk_cci_crop_cycle`;
alter table crop_cycle_input modify column crop_cycle_id int null; 
alter table crop_cycle_input add constraint `fk_cci_crop_cycle` foreign key(`crop_cycle_id`) references crop_cycle(id) on delete set null;
INSERT INTO crop_cycle_input
(id, crop_cycle_id, input_id)
VALUES
(1, 1, 1),
(2, 2, 2);

INSERT INTO crop_cycle
(id, season, start_date, end_date, plot_id, Crop_id, Agronomist_id)
VALUES
(1, 'Summer', '2026-01-01', '2026-04-30', 1, 1, 1),
(2, 'Winter', '2026-06-01', '2026-10-30', 2, 2, 2);

INSERT INTO Harvest (id, date, quantity, crop_cycle_id) VALUES
(1, '2026-04-25', 500, 1),
(2, '2026-10-25', 300, 2);

INSERT INTO produce_lot
(id, lot_number, price_per_unit, Harvest_id)
VALUES
(1, 1001, 35.50, 1),
(2, 1002, 42.00, 2);
desc sale;
INSERT INTO sale
(id, sale_date, payment_status, Buyer_id, produce_lot_id, profit, commission)
VALUES
(1, '2026-04-28', 1, 1, 1, 5000, 500),
(2, '2026-10-28', 0, 2, 2, 3500, 350);
use agritech;
desc user;
drop procedure login;
DROP PROCEDURE IF EXISTS login;

DELIMITER $$

CREATE PROCEDURE login(
    IN p_username VARCHAR(225),
    IN p_password VARCHAR(45),
    OUT p_role VARCHAR(45)
)
BEGIN
    DECLARE v_password VARCHAR(45);
    DECLARE v_role VARCHAR(45);
    DECLARE v_is_active BOOLEAN;

    -- Check whether username exists
    IF NOT EXISTS (
        SELECT 1
        FROM user
        WHERE username = p_username
    ) THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Username does not exist';
    END IF;

    -- Retrieve user details
    SELECT password, role, is_active
    INTO v_password, v_role, v_is_active
    FROM user
    WHERE username = p_username;

    -- Validate password
    IF p_password IS NULL OR v_password <> p_password THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Invalid Credentials';
    END IF;

    -- Check account status
    IF v_is_active = FALSE THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'User is disabled';
    END IF;

    SET p_role = v_role;

END $$

DELIMITER ;
call login("narthika","pass123",@role);
select * from user;

select version();
USE agritech;

DELIMITER $$

CREATE PROCEDURE signup(
    IN p_username VARCHAR(45),
    IN p_password VARCHAR(45),
    IN p_role VARCHAR(45),
    IN p_name VARCHAR(45),
    IN p_buyer_type VARCHAR(45),
    IN p_specialization VARCHAR(45)
)
BEGIN
    DECLARE v_user_id INT;

 
    IF EXISTS (
        SELECT 1 FROM user
        WHERE username = p_username
    ) THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'User already exists';

    ELSE

    
        INSERT INTO user(username, password, role)
        VALUES(p_username, p_password, p_role);

        SET v_user_id = LAST_INSERT_ID();

        -- Farmer signup
        IF p_role = 'Farmer' THEN

            INSERT INTO farmer(name, user_id)
            VALUES(p_name, v_user_id);

        -- Agronomist signup
        ELSEIF p_role = 'Agronomist' THEN

            INSERT INTO agronomist(name, specialization, user_id)
            VALUES(p_name, p_specialization, v_user_id);

        -- Buyer signup
        ELSEIF p_role = 'Buyer' THEN

            INSERT INTO buyer(name, buyer_type, user_id)
            VALUES(p_name, p_buyer_type, v_user_id);

        ELSE
            SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Invalid role';
        END IF;

    END IF;

END $$

-- View to display the farmer and their crop deatils

CREATE VIEW farmer_crop_details AS
SELECT
    f.id AS farmer_id,
    f.name AS farmer_name,
    p.plot_name,
    p.soil_type,
    p.irrigation_type,
    c.name AS crop_name,
    cc.season,
    cc.start_date,
    cc.end_date,
    a.name AS agronomist_name
FROM farmer f
JOIN plot p ON f.id = p.farmer_id
JOIN crop_cycle cc ON p.id = cc.plot_id
JOIN crop c ON cc.crop_id = c.id
JOIN agronomist a ON cc.agronomist_id = a.id;

select * from farmer_crop_details;
-- View to create a sales details
CREATE VIEW produce_sales_details AS
SELECT
    s.id AS sale_id,
    s.sale_date,
    b.name AS buyer_name,
    b.buyer_type,
    pl.lot_number,
    pl.price_per_unit,
    h.quantity,
    s.profit,
    s.commission,
    s.payment_status
FROM sale s
JOIN buyer b ON s.buyer_id = b.id
JOIN produce_lot pl ON s.produce_lot_id = pl.id
JOIN harvest h ON pl.harvest_id = h.id;

select * from produce_sales_details;

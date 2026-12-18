use java_foundation;

select l.id as learner_id,
       l.name as learner_name,
       u.username as username,
       c.primary_contact as email,
       coalesce(a.city,'Not Provided') as city
from learner l join user u on l.user_id = u.id
join contact c on l.contact_id = c.id
left join address a on l.address_id = a.id;


select i.id as instructor_id,
       i.name as instructor_name,
       i.salary as salary,
       u.username as username,
       d.name as department_name,
       c.main_email as email
from instructor i join user u on i.user_id = u.id
join contact c on i.contact_id = c.id
join department d on i.department_id = d.id;
drop procedure get_instructor;
delimiter $$
create procedure get_instructor(in p_id int)
begin
select i.id as instructor_id ,
       i.name as instructor_name ,
       i.salary as salary ,
       u.username as username ,
       u.password as password ,
       d.name as department
from instructor i left join user u on i.user_id = u.id
    left join department d on i.department_id = d.id
    where i.id = p_id;
end $$
call get_instructor(1);

alter table instructor modify column address_id int null;


select l.name as learner_name , c.name as enrolled_course,lc.date_of_enroll as enrolled_date from learner l
     join learner_course lc on l.id = lc.learner_id  join course c on lc.course_id = c.id;


select c.id as course_id,
       c.name as course_name,
       c.fee,
       i.name as instructor_name,
       d.name as department_name
from course c
         JOIN instructor i ON c.instructor_id = i.id
         JOIN department d ON c.department_id = d.id;

select i.name,count(c.id) as "num_of_courses" from course c join instructor i
on c.instructor_id = i.id group by i.name ;

select * from learner;


drop procedure enroll_course;
DELIMITER $$
create procedure enroll_course(in p_learner_id int , in p_course_id int,in p_amount_paid double ,in p_coupon varchar(45) )
begin

    declare v_discount double;
    declare v_course_fee  double;
    if not exists ( select 1 from learner l where l.id = p_learner_id) then signal sqlstate "45000" set message_text = "learner not exists";
    end if;
    if not exists ( select 1 from course c where c.id = p_course_id) then signal sqlstate "45000" set message_text = "course not exists";
    end if;
    if exists (select 1 from learner_course lc where lc.learner_id = p_learner_id and lc.course_id=p_course_id) then signal sqlstate "45000" set message_text="Already enrolled";
    end if;
    select c.fee into v_course_fee from course c where c.id=p_course_id;
    set v_discount =v_course_fee - p_amount_paid;
    insert into learner_course(learner_id,course_id,date_of_enroll,amount_paid,coupon,discount) values(p_learner_id,p_course_id,current_date(),p_amount_paid,p_coupon,v_discount);



end
$$
SELECT * FROM learner;
call enroll_course(1,6,1000.00,'LEARN#12');
select * from learner_course;

select id from learner where name = 'ravena';

DELIMITER $$
create procedure update_learner(in learned_id int,in u_name varchar(45),in u_amount double)
begin
    declare v_coupon varchar(45);
    declare discount double;
    declare exit handler for SQLEXCEPTION
        begin
            rollback ;
            resignal ;
        end ;
    start transaction ;
    select coupon into v_coupon from learner_course where learner_id=learner_id;

end $$

delete from learner where id = 1;

select i.id as instructor_id,i.name as instructor_name,c.name as course_name,c.fee as Course_fee
from instructor i  join course c on i.id = c.instructor_id;

update instructor i join contact c on i.contact_id = c.id set main_email = 'demo@gmail.com' where  i.id = 2;

select * from contact;
INSERT INTO java_foundation.course (id, name, fee, instructor_id, department_id, review_count) VALUES (1, 'Java', 2500, 1, 1, 0);
INSERT INTO java_foundation.course (id, name, fee, instructor_id, department_id, review_count) VALUES (2, 'SQL', 2900, 2, 2, 0);
INSERT INTO java_foundation.course (id, name, fee, instructor_id, department_id, review_count) VALUES (3, 'C', 1500, 1, 1, 0);
INSERT INTO java_foundation.course (id, name, fee, instructor_id, department_id, review_count) VALUES (4, 'OS', 8900, 3, 1, 3);
INSERT INTO java_foundation.course (id, name, fee, instructor_id, department_id, review_count) VALUES (5, 'CN', 1400, 2, 2, 4);
INSERT INTO java_foundation.course (id, name, fee, instructor_id, department_id, review_count) VALUES (6, 'English', 5000, 7, 4, 0);
INSERT INTO java_foundation.course (id, name, fee, instructor_id, department_id, review_count) VALUES (7, 'VLSI', 6700, 5, 5, 0);
INSERT INTO java_foundation.course (id, name, fee, instructor_id, department_id, review_count) VALUES (8, 'Buissness Administration', 5400, 3, 3, 0);



INSERT INTO java_foundation.instructor (id, name, salary, contact_id, address_id, user_id, department_id, lead_id) VALUES (1, 'Mohan R', 5000, 3, 2, 3, 1, null);
INSERT INTO java_foundation.instructor (id, name, salary, contact_id, address_id, user_id, department_id, lead_id) VALUES (2, 'Arun', 40000, 2, 2, 2, 2, 1);
INSERT INTO java_foundation.instructor (id, name, salary, contact_id, address_id, user_id, department_id, lead_id) VALUES (3, 'Narthika', 35000, 1, 1, 1, 1, 1);
INSERT INTO java_foundation.instructor (id, name, salary, contact_id, address_id, user_id, department_id, lead_id) VALUES (5, 'don', 30000, 63, 3, 11, 3, 1);
INSERT INTO java_foundation.instructor (id, name, salary, contact_id, address_id, user_id, department_id, lead_id) VALUES (6, 'nar', 30000, 61, 4, 10, 5, 2);
INSERT INTO java_foundation.instructor (id, name, salary, contact_id, address_id, user_id, department_id, lead_id) VALUES (7, 'Tom', 56000, 5, 4, 13, 4, 2);


INSERT INTO learner (name, contact_id, user_id, address_id)
VALUES
    ('Ben', 2, 2, 1),
    ('Poova', 52, 5, 1),
    ('Anu', 53, 6, 1),
    ('Ravena', 54, 7, 1),
    ('Narthi', 61, 12, 1);

INSERT INTO learner_course
(learner_id, course_id, date_of_enroll,
 amount_paid, coupon, discount)
VALUES
-- Ben
(9, 1, NOW(), 2500, NULL, 0),
(9, 2, NOW(), 2900, NULL, 0),

-- Poova
(10, 2, NOW(), 2600, 'SQL10', 300),
(10, 3, NOW(), 1500, NULL, 0),

-- Anu
(11, 1, NOW(), 2250, 'JAVA10', 250),
(11, 5, NOW(), 1400, NULL, 0),

-- Ravena
(12, 4, NOW(), 8900, NULL, 0),
(12, 6, NOW(), 4500, 'ENG10', 500),

-- Narthi
(13, 1, NOW(), 2500, NULL, 0),
(13, 7, NOW(), 6700, NULL, 0);
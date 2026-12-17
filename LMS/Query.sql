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
call enroll_course(1,6,1000.00,"LEARN#12");
select * from learner_course;

select id from learner where name = "ravena";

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
    select coupon into v_coupon from learner_course where l

end $$

delete from learner where id = 1;

select i.id as instructor_id,i.name as instructor_name,c.name as course_name,c.fee as Course_fee
from instructor i  join course c on i.id = c.instructor_id;



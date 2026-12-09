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
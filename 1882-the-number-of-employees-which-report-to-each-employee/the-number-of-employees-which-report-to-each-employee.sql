# Write your MySQL query statement below
-- select employee_id , name , count(reports_to) as reports_count , avg(age)
-- from Employees
-- group by reports_to


 
with tab as(
    select reports_to as manager, count(reports_to) as cnt , round(avg(age)) as avg
    from Employees
    group by reports_to
    having count(reports_to)>0
)

select tab.manager as employee_id , e.name, tab.cnt as reports_count, tab.avg as average_age
from tab 
left join Employees e
on tab.manager = e.employee_id
order by employee_id;
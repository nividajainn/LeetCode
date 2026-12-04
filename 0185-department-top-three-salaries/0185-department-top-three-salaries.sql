# Write your MySQL query statement below
select d.name as Department , e.name as Employee, e.salary as Salary
from Employee e join Department d
on e.departmentId = d.id
where 3 > (select count(distinct (e2.salary))
            from Employee e2
            where e2.salary > e.salary 
            and e.DepartmentId = e2.DepartmentId); 

/* Counts unique higher salaries, not employees. 
-- We use DISTINCT because multiple employees can have the same salary.
-- e2.salary > e.salary Finds higher salaries.
-- e.DepartmentId = e2.DepartmentId); Compares within the same department.*/
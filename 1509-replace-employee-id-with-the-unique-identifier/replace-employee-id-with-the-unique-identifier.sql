select unique_id,name from Employees e2
left join EmployeeUNI e
on e.id=e2.id;
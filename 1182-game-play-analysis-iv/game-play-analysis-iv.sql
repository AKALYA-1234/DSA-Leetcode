select round(
    count(DISTINCT a.player_id)/
    (select count(distinct player_id) from Activity ),2) 
    as fraction
from Activity a 
join (select player_id,
    min(event_date) as firstdate 
    from Activity 
    group by player_id) a2
on a.player_id=a2.player_id
and datediff(a.event_date,a2.firstdate)=1;
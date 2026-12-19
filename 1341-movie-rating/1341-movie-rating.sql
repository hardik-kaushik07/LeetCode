with cte as(
  SELECT user_id, COUNT(movie_id) AS total_movies FROM MovieRating GROUP BY user_id
 )
 , cte2 as(
 select * from cte where total_movies in (select max(total_movies) from cte)
 )
 , cte3 as(
 select u.name as results from users u inner join cte2 c on u.user_id = c.user_id order by u.name limit 1
 )
 , cte4 as(
 select movie_id, avg(rating) as average_rating
 from movierating where created_at BETWEEN '2020-02-01' AND '2020-02-29' group by movie_id
 )
 , cte5 as(
  select movie_id as movie_id from cte4 where average_rating in (select max(average_rating) from cte4)
 )
 , cte6 as(
  select m.title as results from movies m inner join cte5 c on m.movie_id = c.movie_id order by m.title limit 1
 )
 
 select * from cte3
 
 union all
  
 select * from cte6
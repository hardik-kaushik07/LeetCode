# Write your MySQL query statement below
with cte as(Select product_id, year, quantity, price,
rank() over(partition by product_id order by year) as rnk From Sales)
select product_id, year as first_year, quantity, price from cte Where rnk = 1;
# Write your MySQL query statement below
with cte as(
select stock_name, operation, 
sum(price) as sum from stocks group by stock_name, operation
)
select stock_name, (SUM(case when operation = 'sell' then sum end) - SUM(case when operation = 'buy' then sum end)) as capital_gain_loss from 
cte group by stock_name; 
# Write your MySQL query statement below
WITH temp AS (
    SELECT product_id, MAX(change_date) AS max_date
    FROM Products
    WHERE change_date <= '2019-08-16'
    GROUP BY product_id
)

SELECT p1.product_id,CASE WHEN p1.product_id IN (SELECT product_id FROM temp)THEN (
SELECT p2.new_price FROM Products p2
WHERE p2.product_id = p1.product_id AND p2.change_date = (
                  SELECT max_date
                  FROM temp t
                  WHERE t.product_id = p1.product_id
              )
        )
        ELSE 10
    END AS price
FROM Products p1
GROUP BY p1.product_id;
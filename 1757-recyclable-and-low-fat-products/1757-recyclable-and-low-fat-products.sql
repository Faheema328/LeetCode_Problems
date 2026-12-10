# Write your MySQL query statement below

SELECT product_id 
FROM Products
WHERE low_fats='Y' AND recyclable='Y'; -- Product must be low fat and recyclable

/* Practical Approach:
Select product_id from Products
Filter rows where both low_fats and recyclable are 'Y' */
# Write your MySQL query statement below

SELECT name 
FROM Customer
WHERE referee_id != 2 -- Includes all non-NULL values except 2
OR referee_id IS NULL -- Includes customers without a referee i.e `NULL != 2` evaluates to UNKNOWN(so the row is not selected), not TRUE

/* Practical Approach:
Select customer names where referee_id is not 2 or is NULL */
# Write your MySQL query statement below

SELECT name,population,area
FROM World
WHERE area >= 3000000 -- Area must be at least 3 million
OR population >= 25000000; -- Population must be at least 25 million

/* Practical Approach:
Select countries where area >= 3000000 OR population >= 25000000 */
# Write your MySQL query statement below

SELECT * 
FROM Cinema
WHERE MOD(id,2)=1 -- Select only odd-numbered IDs
AND description != "boring" -- Exclude boring movies
ORDER BY rating DESC; -- Sort ratings from highest to lowest

/* Practical Approach:
Select movies with odd IDs and non-boring descriptions
Sort by rating in descending order */

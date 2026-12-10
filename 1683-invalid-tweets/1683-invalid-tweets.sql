# Write your MySQL query statement below

SELECT tweet_id 
FROM Tweets
WHERE CHAR_LENGTH(content) > 15 -- 'CHAR_LENGTH()' calculates the total no. of chars-->Invalid if content exceeds 15 characters

/* Practical Approach:
Select tweet IDs where content has more than 15 characters */


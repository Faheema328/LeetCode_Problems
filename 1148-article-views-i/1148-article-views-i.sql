# Write your MySQL query statement below

SELECT DISTINCT author_id as id -- 'AS' id only renames the output column, not the original table column
FROM Views
WHERE author_id=viewer_id -- Author viewed their own article-->'AS' alias is not generally available in WHERE
ORDER BY id ASC; -- Sort IDs in ascending order

/* Practical Approach:
Select distinct author IDs where author_id = viewer_id
Sort the IDs in ascending order */
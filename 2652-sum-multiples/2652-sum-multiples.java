class Solution {
    public int sumOfMultiples(int n) {
        int sum=0;
        for(int i=1;i<=n;i++){//Traverse every number from 1 to n (inclusive)
            if(i%3==0 || i%5==0 || i%7==0){//Check whether the number is divisible by 3, 5, or 7
                sum=sum+i;//A number divisible by multiple values must be added only once
            }
        }
        return sum;//Return the total sum
    }
}
/* Practical Approach:
Initialize sum to 0
Traverse every number from 1 to n
Check whether the number is divisible by 3, 5, or 7
If any condition is true, add the number to sum
Add each number only once, even if divisible by multiple values
Return the final sum */
class Solution {
    public boolean isUgly(int n) {
        if(n<=0){//Ugly numbers must be positive
            return false;
        }
        while(n%2==0){//Remove all factors of 2
            n=n/2;
        }
        while(n%3==0){//Remove all factors of 3
            n=n/3;
        }
        while(n%5==0){//Remove all factors of 5
            n=n/5;
        }
        return n==1;//If only 1 remains after removing the factors(2,3,5)-->the number is ugly
    }
}
/* Practical Approach:
If n <= 0, return false
Repeatedly divide n by 2 while divisible
Repeatedly divide n by 3 while divisible
Repeatedly divide n by 5 while divisible
Check whether the remaining value is 1
Return true if yes; otherwise return false */

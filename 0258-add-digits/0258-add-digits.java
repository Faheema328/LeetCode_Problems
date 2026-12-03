class Solution {
    public int addDigits(int num) {
        while(num>=10){//Continue until num becomes a single-digit number
            int sum=0;//Reset sum for every new round of digit addition
            while(num>0){//Extract all digits from the curr number
                int digit=num%10;
                sum=sum+digit;//Add the extracted digit to sum
                num=num/10;
            }
            num=sum;//After extracting all digits, use their sum as the number for the next round
        }
        return num;//Return the final single-digit number
    }
}
/*Practical Approach:
Repeat the process while num has more than one digit
Initialize sum to 0 for each round
Extract the last digit using num % 10
Add the extracted digit to sum
Remove the last digit using num / 10
Replace num with sum after extracting all digits
Return num when it becomes a single digit */
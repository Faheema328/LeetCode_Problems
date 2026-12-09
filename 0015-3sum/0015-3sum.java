class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();//Store all unique triplets whose sum is zero
        int n=nums.length;
        Arrays.sort(nums);//Sort the array so moving pointers helps control the sum
        for(int i=0;i<n-2;i++){//Fix the first element of each triplet-->Stop at length - 2 because we need two more elements
            if(i>0 && nums[i]==nums[i-1]){//Skip duplicate fixed elements to avoid duplicate triplets
                continue;
            }
            int left=i+1;//Start left immediately after the fixed element
            int right=n-1;//Start right at the last index
            while(left<right){//Ensure both left and right point to different indices and stop when they meet or cross
                int sum=nums[i]+nums[left]+nums[right];//Calculate the sum of the three selected elements
                if(sum==0){
                    result.add(Arrays.asList(nums[i],nums[left],nums[right]));//Store the valid triplet
                    left++;//Move both pointers to search for another triplet
                    right--;
                while(left<right && nums[left]==nums[left-1]){//Skip duplicate left values
                    left++;
                }
                while(left<right && nums[right]==nums[right+1]){//Skip duplicate right values
                    right--;
                }
                }
                else if(sum<0){
                    left++;//Sum is too small, so move left forward-->The sorted array(small to big) gives us a larger value
                }
                else{
                    right--;//Sum is too large, so move right backward-->The sorted array(small to big) gives us a smaller value
                }
            }
        }
        return result;//Return all unique triplets
    }
}
/* Practical Approach:
Initialize an empty result list
Sort the given array
Fix the first element using a loop
Skip duplicate fixed elements
Initialize left=i+1 and right=n-1
Calculate the sum of the three elements
If sum equals zero, store the triplet and move both pointers
Skip duplicate left and right values
If sum is negative, move left forward
If sum is positive, move right backward
Repeat until left and right meet
Return the result list */
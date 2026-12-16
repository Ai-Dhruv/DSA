// 1365. How Many Numbers Are Smaller Than the Current Number
// Solved
// Easy
// Topics
// premium lock icon
// Companies
// Hint
// Given the array nums, for each nums[i] find out how many numbers in the array are smaller than it. That is, for each nums[i] you have to count the number of valid j's such that j != i and nums[j] < nums[i].


class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] ans = new int[nums.length];
        for(int i=0; i<nums.length; i++){
            int count = 0;

            for(int j=0; j<nums.length; j++){
                if(nums[j] < nums[i]){
                    count++;
                }
            }
            ans[i] = count;
        }
        return ans;
    }
}
// 39. Combination Sum
// Solved
// Medium
// Topics
// premium lock icon
// Companies
// Given an array of distinct integers candidates and a target integer target, return a list of all unique combinations of candidates where the chosen numbers sum to target. You may return the combinations in any order.

// The same number may be chosen from candidates an unlimited number of times. Two combinations are unique if the frequency of at least one of the chosen numbers is different.

// The test cases are generated such that the number of unique combinations that sum up to target is less than 150 combinations for the given input.


class Solution {

    void fun(int[] a, int n, int idx, List<Integer>diary, int sum, List<List<Integer>>res, int target){
        //Base case

        if(idx == n){
            if(sum == target){
                res.add(new ArrayList<Integer>(diary));
            }
            return;
        }

        //choice 1-> curr element nhi lena hai
        fun(a, n, idx+1, diary, sum, res, target);

        //choice2-> curr element lena hai
        if(sum + a[idx] <= target){
            diary.add(a[idx]);
            sum = sum + a[idx];

            //same idx beacuse elemnet unlimited time le sakte hai

            fun(a,n,idx,diary,sum,res,target);
            diary.remove(diary.size()-1);
            sum = sum - a[idx];
        }
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        int n = candidates.length;
        int sum = 0;
        int idx = 0;
        List<Integer>diary = new ArrayList<>();
        List<List<Integer>>res = new ArrayList<>();

        fun(candidates,n,0,diary,sum,res,target);

        return res;
    }
}

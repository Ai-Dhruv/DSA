// 66. Plus One
// Solved
// Easy
// Topics
// premium lock icon
// Companies
// You are given a large integer represented as an integer array digits, where each digits[i] is the ith digit of the integer. The digits are ordered from most significant to least significant in left-to-right order. The large integer does not contain any leading 0's.

// Increment the large integer by one and return the resulting array o


class Solution {
    public int[] plusOne(int[] digits) {
        

        for(int i=digits.length - 1; i>=0 ; i--){
            if(digits[i] != 9){
                digits[i]++;
                return digits;
            }

            digits[i] = 0;

        }

        // special cse [9,9,9,9]
        int[] result = new int[digits.length + 1];
        result[0] = 1;

        return result;
    }
}
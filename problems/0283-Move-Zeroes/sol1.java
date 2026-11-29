// ==========================================================
// 283. Move Zeroes
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 2 ms (Beats 96%)
// Memory     : 47.4 MB (Beats 59%)
// Link       : https://leetcode.com/problems/move-zeroes/
// ==========================================================

class Solution {
    public void moveZeroes(int[] nums) {
//  if(nums==null ||  nums.length==0) return ;

//  int i=0;
//  for(int num:nums){
//     if(num!=0)
//      nums[i++]=num;
//  }
//   while (i<nums.length){
//     nums[i++]=0;
//   }


     int j = 0;

        // Step 1: Move all non-zero elements to the front
        for (int i = 0; i < nums.length; i++) {

            if (nums[i] != 0) {
                nums[j] = nums[i];
                j++;
            }
        }

        // Step 2: Fill the remaining positions with zeros
        while (j < nums.length) {
            nums[j] = 0;
            j++;
        }


    }
}
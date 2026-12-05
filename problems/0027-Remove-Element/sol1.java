// ==========================================================
// 27. Remove Element
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 42.8 MB (Beats 80%)
// Link       : https://leetcode.com/problems/remove-element/
// ==========================================================

class Solution {
    public int removeElement(int[] nums, int val) {

    int j=0;
   for(int i=0;i<nums.length;i++){
    if(nums[i]!=val){
        nums[j]=nums[i];
        ++j;
    }

   }
   
 


    return j;
   }
}
// ==========================================================
// 26. Remove Duplicates from Sorted Array
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 100%)
// Memory     : 46.2 MB (Beats 58%)
// Link       : https://leetcode.com/problems/remove-duplicates-from-sorted-array/
// ==========================================================

class Solution {
    public int removeDuplicates(int[] nums) {
   int j=0;



for(int i=0;i<nums.length;i++){
    if(nums[j]!=nums[i]){
        nums[++j]=nums[i];
    }

}


return ++j;


//    int j=0;
//    for(int i=1;i<nums.length;i++){
//     if(nums[j]!=nums[i]){
//         nums[++j]=nums[i];
//     }
//    }
//    return ++j;


    }
}
// ==========================================================
// 35. Search Insert Position
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 0 ms (Beats 100%)
// Memory     : 43.9 MB (Beats 93%)
// Link       : https://leetcode.com/problems/search-insert-position/
// ==========================================================

class Solution {
    public int searchInsert(int[] nums, int target) {
        
int s=0;
int e=nums.length-1;
 
while(s<=e){
    int m=s+(e-s)/2;

    if(nums[m]==target){
        
        return m;
    }else if(nums[m]<target){
        s=m+1;
    }else{
        e=m-1;
    }
}
return s;


    }
}
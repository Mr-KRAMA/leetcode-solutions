// ==========================================================
// 217. Contains Duplicate
// Difficulty : Easy
// Language   : Java
// Solution   : #2
// Runtime    : 18 ms (Beats 79%)
// Memory     : 107.7 MB (Beats 57%)
// Link       : https://leetcode.com/problems/contains-duplicate/
// ==========================================================

class Solution {
    public boolean containsDuplicate(int[] nums) {
       Set<Integer>set=new HashSet<>();


       for(int n=0;n<nums.length;n++){
        if(set.contains(nums[n])){
            return true;
        }else {
            set.add(nums[n]);
        }

    
       }

return false;
        
    

    }
}
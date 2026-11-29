// ==========================================================
// 643. Maximum Average Subarray I
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 5 ms (Beats 36%)
// Memory     : 69.2 MB (Beats 50%)
// Link       : https://leetcode.com/problems/maximum-average-subarray-i/
// ==========================================================

class Solution {
    public double findMaxAverage(int[] nums, int k) {
   

    double sum =0;


    for( int i=0;i<k;i++){
        sum+=nums[i];
    }

    double max=sum;

    for( int i=k;i<nums.length;i++){
        sum=sum-nums[i-k]+nums[i];
        max=Math.max(sum,max);
    }
     return max/k;
































//      double sum=0;
//      for(int i=0;i<k;i++){
//         sum+=nums[i];
//      } 
     

//   double max=sum;
//     for(int i=k;i<nums.length;i++){
//         sum=sum-nums[i-k]+nums[i];
//         max=Math.max(sum,max);
    
//     }

//     return max/k;
     



    }
}
// ==========================================================
// 14. Longest Common Prefix
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 60%)
// Memory     : 42.4 MB (Beats 92%)
// Link       : https://leetcode.com/problems/longest-common-prefix/
// ==========================================================

class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs==null || strs.length==0){
            return "";
        }


        for(int i=0;i<strs[0].length();i++){
            char ch =strs[0].charAt(i);

            for(int j=1;j<strs.length;j++){

                if(i>=strs[j].length()||strs[j].charAt(i)!=ch){
                    return strs[0].substring(0,i);
                }
            }

        }

        return strs[0];

    }
}
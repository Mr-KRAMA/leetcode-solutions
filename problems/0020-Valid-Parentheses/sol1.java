// ==========================================================
// 20. Valid Parentheses
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 3 ms (Beats 86%)
// Memory     : 42.9 MB (Beats 75%)
// Link       : https://leetcode.com/problems/valid-parentheses/
// ==========================================================

class Solution {
    public boolean isValid(String s) {

        Stack<Character> stack = new Stack<>();
         

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.peek();
                if ((ch == ')' && top == '(') ||
                        (ch == '}' && top == '{') ||
                        (ch == ']' && top == '[')) {
                    stack.pop();
                } else {
                    return false;
                }
            }
        }

        return stack.isEmpty();

    }
}
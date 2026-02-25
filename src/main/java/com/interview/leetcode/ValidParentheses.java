package com.interview.leetcode;

import java.util.*;

public class ValidParentheses {

    public static void main(String[] args) {

        String input = "()";

        System.out.println("Input : "+isValid(input));
    }

    public static boolean isValid(String s) {
        // Stack to keep track of opening brackets
        Deque<Character> stack = new ArrayDeque<>();

        // for quick lookup
        Map<Character, Character> pairs = new HashMap<>();
        pairs.put(')', '(');
        pairs.put(']', '[');
        pairs.put('}', '{');

        for (char c : s.toCharArray()) {
            //System.out.println(c);
            if (pairs.containsKey(c)) {
                if (stack.isEmpty() || stack.peek() != pairs.get(c)) {
                    return false;
                }
                stack.pop();

            }
            else if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            }
            else{
                return false;
            }
        }

        return stack.isEmpty();
    }
}

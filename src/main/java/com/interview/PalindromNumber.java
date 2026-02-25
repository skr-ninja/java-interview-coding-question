package com.interview;

public class PalindromNumber {

    // 11 22  121121

    public static void main(String[] args) {

        int x= 121;
        System.out.println(isPalindrome2(x));
    }

    public static boolean isPalindrome(int x) {
        String s = String.valueOf(x);
        String rev = new StringBuilder(s).reverse().toString();
        return s.equals(rev);
    }

    public static boolean isPalindrome2(int x) {
        String s = String.valueOf(x);
        String rev = "";
        char[] chars = s.toCharArray();
        for(char c : chars){
            rev += String.valueOf(c);
        }
        if(rev.equals(s)){
        System.out.println("Second Approach : Palindrome");
        }
        return true;
    }

    public static boolean isPalindrome3(int x) {
        // Negative numbers are not palindrome
        if (x < 0) return false;

        int original = x;
        int reversed = 0;

        while (x != 0) {
            int remainder = x % 10;
            reversed = reversed * 10 + remainder;
            x /= 10;
        }

        return original == reversed;
    }
}

package com.interview;


public class PalindromString {

    public static void main(String[] args) {

        String palindrome = "aba";
        if (isPalindrome(palindrome)) {
            System.out.println(" First Approach : Palindrome");
        }

        if (isPalindrome2(palindrome)) {
            System.out.println("Second Approach : Palindrome");
        }

        if (isPalindrome3(palindrome)) {
            System.out.println("Third Approach : Palindrome");
        }

    }

    public static boolean isPalindrome(String str) {
            StringBuilder stringBuilder = new StringBuilder(str).reverse();
            if (stringBuilder.toString().equals(str)) {
                return true;
            }
        return false;
    }



    public static boolean isPalindrome2(String str) {
        int left =0;
        int right = str.length()-1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;

        }
        return true;
    }

    public static boolean isPalindrome3(String str) {
        String reversed = "";
        for (char c : str.toCharArray()) {
            reversed +=c;
        }
        System.out.println(reversed);
        return str.equals(reversed);
    }
}


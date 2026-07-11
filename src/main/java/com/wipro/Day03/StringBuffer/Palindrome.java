package com.wipro.Day03.StringBuffer;

import java.util.Scanner;

public class Palindrome {
	public static void main(String[] args) {
		String s1="ababa";
		s1=s1.toLowerCase().strip();
		int left=0;
		int right=s1.length()-1;
		boolean isPalindrome=true;
		
		while (left < right) {
            if (s1.charAt(left) != s1.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }
        if (isPalindrome) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a palindrome");
        }
	}
}

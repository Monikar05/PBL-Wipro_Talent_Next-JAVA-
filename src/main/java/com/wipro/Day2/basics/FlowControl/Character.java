// Initialize a character variable in a program print alphabet is initialized character is alphabet or letter,digit

package com.wipro.Day2.basics.FlowControl;

import java.util.Scanner;

public class Character {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		char ch=sc.next().charAt(0);
		if(ch>='A' && ch<='Z' || ch>='a' && ch<='z') {
			System.out.println("Alphabet");
		}else if(ch>=0 && ch<=9) {
			System.out.println("DIgit");
		}else {
			System.out.println("Special character");
		}sc.close();
	}
}

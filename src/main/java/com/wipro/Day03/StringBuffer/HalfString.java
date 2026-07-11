package com.wipro.Day03.StringBuffer;

import java.util.Scanner;

public class HalfString {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s1="Tomct";
		s1=s1.strip();
		
		if(s1.length()%2==0) {
			String FirstHalf=s1.substring(0,s1.length()/2);
			System.out.println(FirstHalf);
		}else {
			System.out.println("null");
		}
	}
}

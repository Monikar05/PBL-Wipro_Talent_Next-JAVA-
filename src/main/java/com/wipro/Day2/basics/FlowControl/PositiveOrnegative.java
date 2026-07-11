package com.wipro.Day2.basics.FlowControl;

import java.util.Scanner;

public class PositiveOrnegative {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		if(num==0) {
			System.out.println("Number is Zero");
		}else if(num>0) {
			System.out.println("Number is positive");
		}else {
			System.out.println("Number is Negative");
		}
	}
}

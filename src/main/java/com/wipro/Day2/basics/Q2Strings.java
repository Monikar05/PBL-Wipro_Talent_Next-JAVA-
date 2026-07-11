package com.wipro.Day2.basics;

public class Q2Strings {
	public static void main(String[] args) {
		if(args.length==0) {
			System.out.println("Plese enter two arguments");
			return;
		}
		String Company=args[0];
		String city=args[1];
		System.out.println(Company+" Technologies "+city);
	}
}

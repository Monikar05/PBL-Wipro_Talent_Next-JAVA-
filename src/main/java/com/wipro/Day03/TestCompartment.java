package com.wipro.Day03;

import java.util.Random;

abstract class Compartment{
	public abstract String notice();
}
class FirstClass extends Compartment{
	@Override
	public String notice() {
		return "This is FirstClass";
	}
}
class Ladies extends Compartment{
	@Override
	public String notice() {
		return "This is Ladies compartment";
	}
}
class General extends Compartment{
	@Override
	public String notice() {
		return "This is Generalclass";
	}
}
class LuggageClasses extends Compartment{
	@Override
	public String notice() {
		return "This is Luggage classes";
	} 
}

public class TestCompartment {
	public static void main(String[] args) {
		Compartment[] com=new Compartment[10];
		Random rand=new Random();
	
		for(int i=0;i<com.length;i++) {
			int choice=rand.nextInt(4)+1;
			switch(choice) {
				case 1:
					com[i]=new FirstClass();
					break;
				case 2:
					com[i]=new Ladies();
					break;
				case 3:
					com[i]=new General();
					break;
				case 4:
					com[i]=new LuggageClasses();
					break;
			}
		}
		for(Compartment c:com) {
			System.out.println(c.notice());
		}
	}
}

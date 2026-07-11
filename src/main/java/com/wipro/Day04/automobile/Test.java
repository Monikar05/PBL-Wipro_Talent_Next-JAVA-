package com.wipro.Day04.automobile;

import com.wipro.Day04.automobile.twowheeler.Hero;
import com.wipro.Day04.automobile.twowheeler.Honda;

public class Test {
	public static void main(String[] args) {
		Hero hero=new Hero("Splender","23cs23","manya",67);
		Honda honda=new Honda("Honda123","23cf23","Abhi",45);
		
		System.out.println("Hero name:"+hero.getModelName()+"speed"+hero.getSpeed());
		hero.radio();
		System.out.println("Honda name:"+honda.getModelName()+"speed"+honda.getSpeed());
		honda.cdplayer();
	}
}

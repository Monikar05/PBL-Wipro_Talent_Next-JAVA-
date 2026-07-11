package com.wipro.Day04.Inheritance.music.Test;

import com.wipro.Day04.Inheritance.music.Playable;
import com.wipro.Day04.Inheritance.music.string.Veena;
import com.wipro.Day04.Inheritance.music.wind.Saxophone;

public class Interface {
	public static void main(String[] args) {
		Playable v=new Veena();
		Playable s=new Saxophone();
		
		v.play();
		s.play();
	}
}

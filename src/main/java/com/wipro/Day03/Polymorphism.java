package com.wipro.Day03;

class Shape{
	void drow() {
		System.out.println("Drawing shape");
	}
	void erase() {
		System.out.println("Erasing shape");
	}
}
class Circle extends Shape {
    @Override
    void drow() {
        System.out.println("Drawing Circle");
    }

    @Override
    void erase() {
        System.out.println("Erasing Circle");
    }
}

class Triangle extends Shape {
    @Override
    void drow() {
        System.out.println("Drawing Triangle");
    }

    @Override
    void erase() {
        System.out.println("Erasing Triangle");
    }
}
class Square extends Shape {
    @Override
    void drow() {
        System.out.println("Drawing Square");
    }

    @Override
    void erase() {
        System.out.println("Erasing Square");
    }
}
public class Polymorphism {
	public static void main(String[] args) {
		Shape s;
		s = new Circle();
        s.drow();
        s.erase();

        s = new Triangle();
        s.drow();
        s.erase();

        s = new Square();
        s.drow();
        s.erase();
	}
}

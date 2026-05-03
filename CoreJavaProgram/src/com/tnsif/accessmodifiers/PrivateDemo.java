package com.tnsif.accessmodifiers;

public class PrivateDemo {
	
	private int a=9;
	public String s="Radha";
	void display() {
		System.out.println("welcome");
	}
	public static void main(String[] args) {
		PrivateDemo p=new PrivateDemo();
		System.out.println(p.a);
		System.out.println(p.s);
	p.display();

	}
}

/*
public class Demo {
	PrivateDemo p=new PrivateDemo();
	System.out.println(p.a);                  does'nt get executed because outside the class
	System.out.println(p.s);
p.display();
}
*/

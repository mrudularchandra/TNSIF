package com.tnsif.accessmodifiers;

public class PublicDemo {
	
	public int a=9;
	public String s="Radha";
	void display() {
		System.out.println("welcome");
	}
	public static void main(String[] args) {
		PublicDemo p=new PublicDemo();
		System.out.println(p.a);
		System.out.println(p.s);
	p.display();

	}
}

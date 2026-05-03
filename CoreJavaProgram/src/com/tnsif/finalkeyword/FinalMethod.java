package com.tnsif.finalkeyword;

class Ecommerceplatform{
	final void calculate() {
		System.out.println("base discount 10%");
	}
}

class Amazon extends Ecommerceplatform{
	@Override
	void calculate() {
		System.out.println("base discount 20%");
	}
}

public class FinalMethod {
	public static void main(String[] args) {
		Ecommerceplatform e = new Ecommerceplatform();
		e.calculate();
	}

}

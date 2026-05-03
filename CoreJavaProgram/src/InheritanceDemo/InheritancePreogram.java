package InheritanceDemo;

public class InheritancePreogram {
	public static void main(String[] args) {
		Child c=new Child();
		System.out.println("Child class can access:");
		System.out.println(c.money);
		System.out.println(c.car);
		System.out.println(c.cycle);
		c.drink();
		c.read();
		System.out.println("-----------------------");
		System.out.println("Father class can access:");
		Father f=new Father();
		System.out.println(f.money);
		System.out.println(f.car);
		f.drink();
//		System.out.println(f.cycle);     because Child class is not inherited by Father class
	}

}

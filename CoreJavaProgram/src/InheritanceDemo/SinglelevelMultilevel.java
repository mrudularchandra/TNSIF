package InheritanceDemo;

public class SinglelevelMultilevel {
	public static void main(String[] args) {
		GrandChild gc=new GrandChild();
		System.out.println("GradChild class can access:");
		System.out.println(gc.money);
		System.out.println(gc.car);
		gc.drink();
		System.out.println(gc.cycle);
		gc.read();
		System.out.println(gc.cls);
		gc.hobbie();
		
		System.out.println("-----------------------");
		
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
	}

}

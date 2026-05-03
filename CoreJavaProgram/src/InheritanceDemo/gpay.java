package InheritanceDemo;

public class gpay extends payment{
	void process() {
		System.out.println("processing via gpay.....");
	}
	void display() {
		super.process();
		process();
	}

}

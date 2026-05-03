package InheritanceDemo;

public class pushnotification extends notification{
	String mess="push notif";
	void dis() {
		System.out.println("child: "+mess);
		System.out.println("parent: "+super.mess);
	}
}

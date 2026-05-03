package constrctordemo;

public class ConExample {
	ConExample(){
		System.out.println("default con");
	}
	ConExample(int a, String b){
		System.out.println("2 parameter");
	}
	ConExample(int r){
		System.out.println("1 parameter");
	}
	public static void main(String[] args) {
		ConExample c=new ConExample();
		ConExample c1=new ConExample(1, "mrudula");
		ConExample c2=new ConExample(9);
		ConExample c3=new ConExample(6, "neha");
	}
}

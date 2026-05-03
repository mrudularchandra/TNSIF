package com.tnsif.staticdemo;

class Stu{
	String name;
	int id;
	static String collegename="atria";
	public Stu(String name, int id) {
		super();
		this.name = name;
		this.id = id;
		this.collegename = collegename;
	}
	void showdetails() {
		System.out.println("student: "+name+"| id: "+id+"| college name: "+collegename);
	}
}

public class Staticvariabledemo {
	public static void main(String[] args) {
		Stu s1 = new Stu("guru",1);
		Stu s2 = new Stu("neha",2);
		s1.showdetails();
		s2.showdetails();
	}

}

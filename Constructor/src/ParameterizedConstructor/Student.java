package ParameterizedConstructor;

public class Student {

	int id;
	String name;
	//parameterized constructor
	
	Student(int i, String n){
		id=i;
		name=n;
	}
	
	void display() {
		System.out.println("Student ID is:" +id);
		System.out.println("Student Name is: "+name);
	}
	
	public static void main(String[] args) {
		Student s1=new Student(101,"Manjiri");
		Student s2=new Student(102,"Vikas");
		
		s1.display();
		s2.display();
	}
}

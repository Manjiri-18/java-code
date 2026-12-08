package DefaultConstructor;

public class Student {

		Student()
		{
			System.out.println("Default Constructor");
		}
		
		void display()
		{
			System.out.println("Welcome to java");
		}
		
		public static void main(String[] args) {
			Student s1 = new Student();
			s1.display();
		}
}

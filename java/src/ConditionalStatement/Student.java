package ConditionalStatement;

public class Student {

	public static void main(String[] args) {
		System.out.println("Main Start");
		
		int marks=85;
		
		if(marks>=35) {
			System.out.println(".....Pass......");
		}
		System.out.println("Main End");
		
		if(!(marks<=35)) {
			System.out.println("You are fail");
		}
	}
}

package uniProject;

public class University {
	public static void main(String[] args) {
		college c=new College();
		Student std= c.addStudent();
		System.out.println("Student Details "+std.sid+" "+std.sname+" "+std.address);;
	}
}

package ParameterizeMethodMiniProject;

public class company {

	public void displayEmployeeDetails(Employee emp) {
		System.out.println("--------Employee Details-------");
		System.out.println("Employee ID:" +emp.eid);
		System.out.println("Employee Name:" +emp.ename);
		System.out.println("Employee Address:" +emp.address);
		
	}
	
	public void displayAllEmployeeDetails(AllEmployee all) {
		System.out.println("---------------------------");
		System.out.println("Employee ID :" +all.emp1.eid);
		System.out.println("Employee Name:" +all.emp1.ename);
		System.out.println("Employee Address :" +all.emp1.address);
		
		System.out.println("---------------------------");
		System.out.println("Employee ID :" +all.emp2.eid);
		System.out.println("Employee Name:" +all.emp2.ename);
		System.out.println("Employee Address :" +all.emp2.address);
		
		System.out.println("---------------------------");
		System.out.println("Employee ID :" +all.emp3.eid);
		System.out.println("Employee Name:" +all.emp3.ename);
		System.out.println("Employee Address :" +all.emp3.address);
		
		System.out.println("---------------------------");
		System.out.println("Employee ID :" +all.emp4.eid);
		System.out.println("Employee Name:" +all.emp4.ename);
		System.out.println("Employee Address :" +all.emp4.address);
		
	}
	
	public static void main(String[] args) {
		Department d = new Department();
		d.addEmployee();
		d.addAllEmployee();
	}
}

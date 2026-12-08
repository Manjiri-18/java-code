package employeedetails;

public class Company {

	public static void main(String[] args) {
		Department d = new Department();
		Employee emp = d.addEmployee();
		System.out.println("Employee Details:" +emp.eid+" " + emp.ename+ " "+emp.salary);
		AllEmployee all = d.addAllEmployee();
		System.out.println(all.emp1.eid+" "+all.emp1.ename + " " +all.emp1.salary);
		System.out.println(all.emp2.eid+" "+all.emp2.ename + " " +all.emp2.salary);
		System.out.println(all.emp3.eid+" "+all.emp3.ename + " " +all.emp3.salary);
		System.out.println(all.emp4.eid+" "+all.emp4.ename + " " +all.emp4.salary);
		System.out.println(all.emp5.eid+" "+all.emp5.ename + " " +all.emp5.salary);

	}
}

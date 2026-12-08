package employeedetails;

public class Department {
	
	public Employee addEmployee() {
		Employee emp = new Employee();
		emp.eid=101;
		emp.ename = "Manjiri";
		emp.salary = 10000;
		
		return emp;
	}
	
	public AllEmployee addAllEmployee() {
		AllEmployee all = new AllEmployee();
		all.emp1.eid=102;
		all.emp1.ename="Gauri";
		all.emp1.salary= 15000;
		
		all.emp2.eid=103;
		all.emp2.ename="Raju";
		all.emp2.salary= 20000;
		
		all.emp3.eid=104;
		all.emp3.ename="Vikas";
		all.emp3.salary= 150000;
		
		all.emp4.eid=105;
		all.emp4.ename="Rita";
		all.emp4.salary= 30200;
		
		all.emp5.eid=106;
		all.emp5.ename="Sid";
		all.emp5.salary= 50000;
		
		return all;
	}
}

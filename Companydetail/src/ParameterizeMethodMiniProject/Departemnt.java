package ParameterizeMethodMiniProject;

public class Departemnt {

	
public void addEmployee() {
		Employee emp=new Employee();
		emp.eid = 101;
		emp.ename= "Maya";
		emp.address="Pune";
		Company com = new Company();
		com.displayEmployeeDetails(emp);
		
}

public void addAllEmployee() {
	AllEmployee all = new AllEmployee();
	all.emp1.eid=102;
	all.emp1.ename="Keshav";
	all.emp1.address="Mumbai";
	
	all.emp2.eid=103;
	all.emp2.ename="Madhav";
	all.emp2.address="PCMC";
	
	all.emp3.eid=104;
	all.emp3.ename="Riya";
	all.emp3.address="Lonavala";
	
	all.emp4.eid=105;
	all.emp4.ename="Rita";
	all.emp4.address="Nashik";
	
	Company com = new Company();
	com.displayAllEmployeeDetails(all);
}
}

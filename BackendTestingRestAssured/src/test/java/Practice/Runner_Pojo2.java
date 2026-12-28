package Practice;

 class employee {
int employeeId;
String empName;
Department department;
double salary;
public int getEmployeeId() {
	return employeeId;
}
public void setEmployeeId(int employeeId) {
	this.employeeId = employeeId;
}
public String getEmpName() {
	return empName;
}
public void setEmpName(String empName) {
	this.empName = empName;
}
public Department getDepartment() {
	return department;
}
public void setDepartment(Department department) {
	this.department = department;
}
public double getSalary() {
	return salary;
}
public void setSalary(double salary) {
	this.salary = salary;
}
public employee(int employeeId, String empName, Department department, double salary) {
	super();
	this.employeeId = employeeId;
	this.empName = empName;
	this.department = department;
	this.salary = salary;
}

public employee() {
	
}


}
class Department{
	
	int deptId;
	String deptname;
	public int getDeptId() {
		return deptId;
	}
	public void setDeptId(int deptId) {
		this.deptId = deptId;
	}
	public String getDeptname() {
		return deptname;
	}
	public void setDeptname(String deptname) {
		this.deptname = deptname;
	}
	public Department(int deptId, String deptname) {
		super();
		this.deptId = deptId;
		this.deptname = deptname;
	}
	public Department() {
		
	}

	
}


public class Runner_Pojo2{
	public static void main(String[] args) {
		
	
	employee e=new employee(10,"zxcvb",new Department(10,"ghjk"),2000.0);
	System.out.println(e.salary);
	}
	
}
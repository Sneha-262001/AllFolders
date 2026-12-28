package Practice;

import java.util.List;

class run1{
	
	int id;
	String name;
	double salary;
	String department;
	public run1(int id, String name, double salary, String department) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.department = department;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	
	public run1() {
		
	}
}
	
	
	
	
	


public class Runner_Pojo {
	public static void main(String[] args) {
		
	
run1 r=new run1(10,"adk",25000.0,"dh");
System.out.println(r.id);
System.out.println(r.department);
	
	}
}

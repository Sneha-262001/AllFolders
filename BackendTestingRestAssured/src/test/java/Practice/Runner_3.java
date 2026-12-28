package Practice;

import java.util.ArrayList;
import java.util.List;

class run{
	
	String companyName;
	List employees;
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public List getEmployees() {
		return employees;
	}
	public void setEmployees(List employees) {
		this.employees = employees;
	}
	public run(String companyName, List employees) {
		super();
		this.companyName = companyName;
		this.employees = employees;
	}
	
	public run() {
		
		
	}
	
	
}
class Employees{
	
	
	
	
	
	int id;
	String name;
	String role;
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
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public Employees(int id, String name, String role) {
		super();
		this.id = id;
		this.name = name;
		this.role = role;
	}
	
	public Employees() {
		
	}	
	
}
public class Runner_3 {
	public static void main(String[] args) {
		

		Employees e=new Employees(10,"xcvb","zxcvb");
		Employees e1=new Employees(20,"dfghjk","asdfghj");
		
		List l=new ArrayList<>();
		l.add(e);
		l.add(e1);
		run r=new run("sdfghj",l );
		System.out.println(r.getCompanyName());
		List emp = r.getEmployees();
		for(Object emps : emp) {

		    Employees ef = (Employees) emps;

		    System.out.println(ef.getId());
		    System.out.println(ef.getName());
		    System.out.println(ef.getRole());
		}
		
		
		
		
		
		
	}
}

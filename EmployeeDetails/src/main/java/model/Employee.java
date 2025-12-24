package model;

public class Employee {
	
	private int id;
	private String name;
	private String department;
	private String designation;
	private double salary;
	private String salary_band;
	
	public Employee() {
	}
	
	public Employee(int id, String name, String department, String designation, double salary, String salary_band) {
		
		this.id = id;
		this.name = name;
		this.department = department;
		this.designation = designation;
		this.salary = salary;
		this.salary_band = salary_band;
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
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getDesignation() {
		if(salary >= 0 && salary < 30000) {
			designation="Junior Developer";
		}
		else if(salary > 30000 && salary < 70000 ) {
			designation = "Senior Developer";
		}
		else {
			designation = "Manager";
		}
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getSalary_band() {
		if(salary >= 0 && salary < 30000) {
			salary_band="LOW";
		}
		else if(salary > 30000 && salary < 70000 ) {
			salary_band = "MIDIUM";
		}
		else {
			salary_band = "HIGH";
		}
		return salary_band;
	}

	public void setSalary_band(String salary_band) {
		this.salary_band = salary_band;
	}

}

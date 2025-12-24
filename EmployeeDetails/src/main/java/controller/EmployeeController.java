package controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import model.Employee;

@RestController
@RequestMapping("employees")

public class EmployeeController {
	
	private List<Employee> employeeList = new ArrayList<>();
	
	@PostMapping
	public String addEmployee(@RequestBody Employee employee ) {
		employeeList.add(employee);
		return "Employee Details Added Successfully"; 
	}
	
	@GetMapping
	public List<Employee> getAllEmployees(){
		return employeeList;
	}
	
	@GetMapping("/{id}")
	public Employee getEmployeeById(@PathVariable int id) {
		for(Employee e : employeeList) {
			if(e.getId() == id) {
				return e;
			}
		}
		return null;
	}
	
	@PutMapping("/{id}")
	public String updateEmployee(@PathVariable int id , @RequestBody Employee update) {
		for(Employee e : employeeList) {
			if(e.getId() == id) {
				
				if (update.getDepartment() != null && !update.getDepartment().equals(e.getDepartment())) {
	                return "department can't be changed";
	            }
				e.setId(update.getId());
				e.setName(update.getName());
				e.setSalary(update.getSalary());
				return "Employee Details Updated Successfully";
				
			}
		}
		return "Employee Id Not Founded!...";	
	}
	
	@DeleteMapping("/{id}")
	public String deleteEmployee(@PathVariable int id) {
		boolean removed = employeeList.removeIf(e -> e.getId() == id);
		if(removed) {
			return "Employee Details Deleted Successfully";
		}
		else {
			return "Employee Id Not Found";
		}
		
	}
	

}

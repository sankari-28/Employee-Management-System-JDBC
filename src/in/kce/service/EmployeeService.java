package in.kce.service;

import java.util.ArrayList;

import in.kce.bean.Employee;
import in.kce.dao.EmployeeDAO;

public class EmployeeService {
	EmployeeDAO empdao = new EmployeeDAO() ;	
	public boolean saveEmployee(int empId,String empName,String desig) {
		Employee emp=new Employee();
		emp.setEmpId(empId);
		emp.setEmpName(empName);
		emp.setDesignation(desig);
		boolean result = empdao.saveEmployee(emp);
		return result;
	}
	
	public boolean updateEmployee(int empId , String desig)
	{
		Employee e = new Employee();
		e.setEmpId(empId);
		e.setDesignation(desig);
		boolean result = empdao.updateEmployee(e);
		return result;
	}
	
	public boolean deleteEmployee(int empId)
	{
		boolean result = empdao.deleteEmployee(empId);
		return result;
	}
	
	public Employee getEmployee(int empId)
	{
		Employee emp = empdao.getEmployee(empId);
		return emp;
	}
	
	public ArrayList<Employee> getAllEmployees()
	{
		ArrayList<Employee> list = empdao.getAllEmployees();
		return list;
	}
}

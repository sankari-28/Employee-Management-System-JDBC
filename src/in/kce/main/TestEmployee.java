package in.kce.main;
import java.util.ArrayList;
import java.util.Scanner;

import in.kce.bean.Employee;
import in.kce.service.EmployeeService;

public class TestEmployee {
public static void main(String[] args) {
	@SuppressWarnings("resource")
	Scanner sc = new Scanner(System.in);
	EmployeeService employeeService=new EmployeeService();
	while(true)
	{
		System.out.println("Employee Management" + " "
				+ "1.Store Employee" + " "
				+ "2.Update Employee" + " "
				+ "3.Delete Employee" + " "
				+ "4.Fetch One Employee" + " "
				+ "5.Fetch All Employee" + " "
				+ "6.Exit");
		
		System.out.println("\nEnter your choice :");
		int option = sc.nextInt();
		
		switch (option) 
		{
			case 1: 
				System.out.println("\nEnter Employee ID :");
				int id = sc.nextInt();
				sc.nextLine();
				System.out.println("\nEnter Employee Name :");
				String name = sc.nextLine();
				System.out.println("\nEnter Employee Designation :");
				String desig = sc.nextLine();
				
				boolean result=employeeService.saveEmployee(id, name, desig);
				if(result) {
					System.out.println("\nEmployee data saved successfully");
				}
				else
				{
					System.out.println("\nEmployee not saved !");
				}
				break;
				
			case 2:
				System.out.println("\nEnter Employee ID :");
				int id1 = sc.nextInt();
				sc.nextLine();
				System.out.println("\nEnter Employee Designation :");
				String desig1 = sc.nextLine();
				
				boolean result1 = employeeService.updateEmployee(id1, desig1);
				if(result1) {
					System.out.println("\nEmployee data updated successfully");
				}
				else
				{
					System.out.println("\nEmployee not updated !");
				}
				break;
				
			case 3:
				System.out.println("\nEnter Employee ID :");
				int id2 = sc.nextInt();
				sc.nextLine();
				
				boolean result2 = employeeService.deleteEmployee(id2);
				if(result2) {
					System.out.println("\nEmployee data deleted successfully");
				}
				else
				{
					System.out.println("\nEmployee not deleted !");
				}
				break;
			
			case 4:
				System.out.println("\nEnter Employee ID :");
				int id3 = sc.nextInt();
				sc.nextLine();
				
				Employee emp = employeeService.getEmployee(id3);
				if(emp != null) {
					System.out.println("\nEmployee Id : " + emp.getEmpId() + "\nEmployee Name :" + emp.getEmpName() + "\nEmployee Designation :" + emp.getDesignation() );
				}
				else
				{
					System.out.println("\nEmployee not Found !");
				}
				break;
				
			case 5:
				ArrayList<Employee> list = employeeService.getAllEmployees();
				if(list.isEmpty() || list == null) {
					System.out.println("\nEmployee not Found !");
				}
				else
				{
					for(Employee e : list)
					{
						System.out.println("\nEmployee Id : " + e.getEmpId() + 
										   "\nEmployee Name :" + e.getEmpName() + 
										   "\nEmployee Designation :" + e.getDesignation() );
					}
				}
				break;
				
			case 6:
				System.out.println("Program Exited");
				sc.close();
				return;
				
			default:
				System.out.println("Invalid Choice!");
				
		}
	}
}
}

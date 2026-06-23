package in.kce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import in.kce.bean.Employee;
import in.kce.util.DBUtil;

public class EmployeeDAO {
	//Store Employee
	public boolean saveEmployee(Employee employee) {
		
		Connection connection=DBUtil.getConnection();
		String query="insert into employee2 values (?,?,?)";
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, employee.getEmpId());
			preparedStatement.setString(2, employee.getEmpName());
			preparedStatement.setString(3, employee.getDesignation());
			int row=preparedStatement.executeUpdate();
			if(row>=1) {
				return true;
			}
				
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
	//update Employee
	public boolean updateEmployee(Employee employee) {
	
		Connection connection=DBUtil.getConnection();
		String query1 = "update employee2 set designation = ? where empId = ?";
		try {
			PreparedStatement ps = connection.prepareStatement(query1);
			ps.setString(1,employee.getDesignation());
			ps.setInt(2,employee.getEmpId());
			int rows = ps.executeUpdate();
			if(rows >= 1)
			{
				return true;
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	
	//delete Employee
	public boolean deleteEmployee(int empId) {
		//
		Connection connection=DBUtil.getConnection();
		String query2 = "delete from employee2 where empId = ?";
		try {
			PreparedStatement ps = connection.prepareStatement(query2);
			ps.setInt(1, empId);
			int rows = ps.executeUpdate();
			if(rows >= 1)
			{
				return true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
		
	}
	//fetch one employee
	public Employee getEmployee(int empId) {
		
		Connection connection=DBUtil.getConnection();
		String query3 = "select * from employee2 where empId = ?";
		try {
			PreparedStatement ps = connection.prepareStatement(query3);
			ps.setInt(1, empId);
			ResultSet rs = ps.executeQuery();
			while(rs.next())
			{
				Employee e = new Employee();
				e.setEmpId(rs.getInt(1));
				e.setEmpName(rs.getString(2));
				e.setDesignation(rs.getString(3));
				return e;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return null;
		
	}
	//fetch all employees
	public ArrayList<Employee> getAllEmployees(){
		// 
		Connection connection=DBUtil.getConnection();
		ArrayList<Employee> list = new ArrayList<Employee>();
		String query4 = "select * from employee2";
		try {
			PreparedStatement ps = connection.prepareStatement(query4);
			ResultSet rs = ps.executeQuery();
			while(rs.next())
			{
				Employee e1 = new Employee();
				e1.setEmpId(rs.getInt(1));
				e1.setEmpName(rs.getString(2));
				e1.setDesignation(rs.getString(3));
				list.add(e1);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
}

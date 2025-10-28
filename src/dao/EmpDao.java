package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.model.Employee;
import com.utility.DBUtility;

public class EmpDao {
	
	
	public int addEmp(Employee employee) {
		
	Connection connection=DBUtility.dbConnection();
	
	String SQLQuery="Insert Into empdetail values(?,?,?,?,?)";
	
	int affectedRows=0;
	
	try {
		
	 PreparedStatement  preparedStatement=connection.prepareStatement(SQLQuery);
	
	preparedStatement.setInt(1, employee.getEmpId());
	
	preparedStatement.setString(2, employee.getName());
	
	preparedStatement.setDouble(3, employee.getSalary());
	
	preparedStatement.setString(4, employee.getDepartment());
	
	preparedStatement.setInt(5, employee.getAge());
	
	  affectedRows=preparedStatement.executeUpdate();
	
	
	}catch(SQLException e) {
		
		System.out.println("SQLException Occured"+e.getMessage());
	}
		
		
		
		return affectedRows;
		
	}
	
	
	
	
	
	
	
	public int deleteEmployee(int empId) {
		
	Connection connection=DBUtility.dbConnection();
	
	String query="Delete from empdetail Where empId=? ";
	
	int affectedRows=0;
	
	try {
	
	
PreparedStatement preparedStatement=connection.prepareStatement(query);

preparedStatement.setInt(1, empId);

     affectedRows=preparedStatement.executeUpdate();


	}catch(SQLException e) {
		
		System.out.println("SQL EXception Occuredd"+e.getMessage());
	}
		
		
		return affectedRows;
	}
	
	
	
	
	
	public int updateEmployee(Employee employee) {
		
	Connection connection=DBUtility.dbConnection();
	
	String sqlQuery="Update empdetail set name=?,salary=?,department=?,age=? ";
	
   int rowsAffected=0;
	
	try {
	
   PreparedStatement preparedStatement =connection.prepareStatement(sqlQuery);
   
   preparedStatement.setString(1, employee.getName());
   
   preparedStatement.setDouble(2, employee.getSalary());
   
   preparedStatement.setString(3, employee.getDepartment());
   
   preparedStatement.setInt(4, employee.getAge());
   
    rowsAffected=preparedStatement.executeUpdate();
   
   
	}catch(SQLException e) {
		
		System.out.println("SQL EXception Occuredd"+e.getMessage());
	}
		
		return rowsAffected;
		
		
	}
	
	
	public List<Employee>getAllEmp(){
      
		List<Employee>emplist=new ArrayList<Employee>();
		
	Connection connection=	DBUtility.dbConnection();
	
	String sqlQuery="Select * from empdetail";
	
	try {
		
	PreparedStatement preparedStatement=connection.prepareStatement(sqlQuery);
	
	ResultSet resultSet=preparedStatement.executeQuery();
	
	while(resultSet.next()) {
		
		int empId=resultSet.getInt("empId");
		String name=resultSet.getString("name");
		double salary=resultSet.getDouble("salary");
		String department=resultSet.getString("department");
		int age=resultSet.getInt("age");
		
		Employee employee=new Employee(empId,name,salary,department,age);
		
		emplist.add(employee);
		
	}
	
	}catch(SQLException e) {
		
		System.out.println("SQL EXception Occured !!"+e.getMessage());
	}
	
		return emplist;
		
	}
	
	

}

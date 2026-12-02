package com.learning.main;

//import java.sql.DriverManager;
//import java.sql.SQLException;

//public class Main {
//	public static void main(String[] args)throws SQLException {
	//	DriverManager.getConnection("jdbc:mysql://localhost:3306/RadhaJDBC","root","root")
	//	.createStatement().executeUpdate("insert into employee(id,name,gender,salary)value(2,'Shyam','Male',10000)");
	//	System.out.println("congrats..............");
		
	//}

//}
import java.sql.SQLException;

import com.learning.dao.EmployeeDao;
import com.learning.dao.EmployeeDaoImpl;
import com.learning.entity.Employee;

public class Main {

	public static void main(String[] args) throws SQLException {

		Employee e = new Employee(13, "Fatima", "Female", 70000);

		EmployeeDao edao = new EmployeeDaoImpl();
		
//		edao.saveEmployee(e);
//		edao.updateEmployee(e);
		edao.deleteEmployeeById(13);
		
		System.out.println("Congrats............");
		

		
		
	}

}

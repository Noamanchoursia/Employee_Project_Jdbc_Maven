package maven_jdbc_project1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeOp {
	
	int result;

	public void insertEmployee(int id, String name, String role, float salary) throws SQLException {
		
		Connection cn = DbConfig.getConnection();
	
		String query = "insert into employee values(?,?,?,?)";
		PreparedStatement ps = cn.prepareStatement(query );
		ps.setInt(1 ,id);
		ps.setString(2, name);
		ps.setString(3, role);
		ps.setFloat(4, salary);
		
		 result = ps.executeUpdate();
		System.out.println(" one row inserted ");
		
	}
	
	public void updateEmployeeByID(int id ,String name) throws SQLException {
		Connection cn = DbConfig.getConnection();
		
		String query = "update employee set name = ? where id = ?";
		PreparedStatement ps = cn.prepareStatement(query);
	
		
		ps.setString(1, name);
		ps.setInt(2, id);
		
		result = ps.executeUpdate();
		
		System.out.println(result + " row updated");
		
	}
	
	
	public void deleteEmployeeByID(int id ) throws SQLException {
		Connection cn = DbConfig.getConnection();
		
		String query = "delete from employee where id = ?";
		PreparedStatement ps = cn.prepareStatement(query);
	
		
		ps.setInt(1, id);
		
		result = ps.executeUpdate();
		
		System.out.println(result + " row deleted");
		
	}
	
	public void selectEmployeeByID(int id ) throws SQLException {
		Connection cn = DbConfig.getConnection();
		
		
		String query = "select * from employee where id = ?";
		PreparedStatement ps = cn.prepareStatement(query);
	
		
		ps.setInt(1, id);
		
		ResultSet result = ps.executeQuery();
	
		print(result);
		
	}
	
	public void print(ResultSet result) throws SQLException {
		  while (result.next()) {

	            System.out.println("ID : " + result.getInt(1));
	            System.out.println("Name : " + result.getString(2));
	            System.out.println("Role : " + result.getString(3));
	            System.out.println("Salary : " + result.getFloat(4));

	        }
		
	}

	public void selectAllEmployee() throws SQLException {
		
		Connection cn = DbConfig.getConnection();
		
		String query = "select * from employee";		
		PreparedStatement ps = cn.prepareStatement(query);		
		ResultSet result = ps.executeQuery();
		
	    print(result);
			
	    
	    
		  
	}
  
	

}

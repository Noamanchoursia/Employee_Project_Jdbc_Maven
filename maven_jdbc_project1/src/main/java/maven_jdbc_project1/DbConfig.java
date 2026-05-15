package maven_jdbc_project1;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConfig {

	
 public static Connection getConnection(){
	 
	 Connection cn = null;
	try {
		
		String url = "jdbc:mysql://localhost:3306/maven_employee_task_project?createDatabaseIfNotExist=true";
		
		String userId = "root";
		String pass = "root";
		
		cn = DriverManager.getConnection(url, userId, pass);
		
		System.out.println("Db Connected");
		
		
		
		
	}catch(Exception e) {
		e.printStackTrace();
	}
	

	return cn;
	
	
}

}


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LibraryCrudOp {

	Connection cn;
	PreparedStatement ps;

	// insert data into table ;
	public void insertData(int id, String name, int price) {

		try {

			cn = DbConfig.getConnection();

			String query = " insert into library valueS(?,?,?)";
			ps = cn.prepareStatement(query);

			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setInt(3, price);

			int result = ps.executeUpdate();
			System.out.println(result + " inserted ");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	// update table by id  ;
	public void updateDataByID(int id, String name) {

		try {

			cn = DbConfig.getConnection();

			String query = " update libray set bookname  =  ? where id = ?";
			ps = cn.prepareStatement(query);

			ps.setString(1, name);
			ps.setInt(2, id);

			int result = ps.executeUpdate();
			System.out.println(result + " updated");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	// delete table from employee ;
	public void deleteDataByID(int id) {

		try {

			cn = DbConfig.getConnection();

			String query = " delete from library  where id = ?";
			ps = cn.prepareStatement(query);

			ps.setInt(1, id);

			int result = ps.executeUpdate();
			System.out.println(result + " updated");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
    
	
	// select all from employye
	public void selectAllfromlibrary() {
			
			try {
				
				cn = DbConfig.getConnection();
			
				String query = " select * from library ";
				ps = cn.prepareStatement(query);

		
				ResultSet result = ps.executeQuery();
				Print(result);
				
				
			}catch(Exception e ) {
				e.printStackTrace();
			}
			
		}

	private void Print(ResultSet rs) throws SQLException {
		

		    while (rs.next()) {

		        System.out.println(
		            rs.getInt("id") + " " +
		            rs.getString("name") + " " +
		            rs.getString("role") + " " +
		            rs.getInt("salary")
		        );
		    
		}
		}
		
	}



package jdbcpackage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
//import java.sql.Statement;
import java.sql.PreparedStatement;

public class UpdateOperation {

	public static void main(String[] args) throws SQLException {

		Connection conn = null;
		// Statement st = null;
		PreparedStatement ps = null;

		String path = "com.mysql.cj.jdbc.Driver";

		String url = "jdbc:mysql://localhost:3306/batch1247db";
		String uname = "root";
		String password = "root";

		String updateQuery = "update student set name=?,marks=? where roll=?";

		// STEP 1 --> Load the Driver class
		try {
			// STEP 1 --> Load the Driver class
			Class.forName(path);
			System.out.println("Driver class loaded successfully");

			// STEP 2 --> Establish the connection
			conn = DriverManager.getConnection(url, uname, password);
			System.out.println("Connection established successfully");

			// STEP 3 -->Create a statement object

//					st = conn.createStatement();
//					System.out.println("Statement Object Created successfully");

			// Using prepared statement
			ps = conn.prepareStatement(updateQuery);
			System.out.println("Statement Object Created successfully");

			
			ps.setString(1, "Vaibhu"); // set name
			ps.setInt(2,50);// set marks
			ps.setInt(3, 6); // set roll no

			// Execute the query

//					 rs = st.executeQuery(query);
//					System.out.println("Query executed successfully");
			int ack = ps.executeUpdate();
			if (ack > 0) {
				System.out.println("Data updated successfully");
			} else {
				System.out.println("Data updation failed");
			}

		} catch (ClassNotFoundException e) {
			System.out.println("Driver class not found");
			e.printStackTrace();

		} catch (SQLException e) {
			System.out.println("Connection Failed");
			e.printStackTrace();
		} finally {
			// STEP 6 ---> Close the resources

//					if (st != null)
//						st.close();

			if (ps != null)
				ps.close();

			if (conn != null)
				conn.close();

			System.out.println("Resources closed successfully");
		}

	}

}

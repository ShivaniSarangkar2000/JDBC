package jdbcpackage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectOperation {

	public static void main(String[] args) throws SQLException {

		Connection conn = null;
		Statement st = null;
		ResultSet rs = null;
		String path = "com.mysql.cj.jdbc.Driver";

		String url = "jdbc:mysql://localhost:3306/batch1247db";
		String uname = "root";
		String password = "root";

		String query = "select * from student";
		// STEP 1 --> Load the Driver class
		try {
			// STEP 1 --> Load the Driver class
			Class.forName(path);
			System.out.println("Driver class loaded successfully");

		

			// STEP 2 --> Establish the connection
			conn = DriverManager.getConnection(url, uname, password);
			System.out.println("Connection established successfully");

			// STEP 3 -->Create a statement object
			st = conn.createStatement();
			System.out.println("Statement Object Created successfully");

			// STEP 4 --> Execute the query
			rs = st.executeQuery(query);
			System.out.println("Query executed successfully");

			// STEP 5 --> Process the result set
			System.out.println("--------------------------------------------------------");
			while (rs.next()) {
				int r = rs.getInt("roll");
				String n = rs.getString("name");
				int m = rs.getInt("marks");
				System.out.println("Roll : " + r + " Name : " + n + " Marks :" + m);
				// System.out.println("------------------------------------------------------");
			}
			System.out.println("------------------------------------------------------");

		} catch (ClassNotFoundException e) {
			System.out.println("Driver class not found");
			e.printStackTrace();

		} catch (SQLException e) {
			System.out.println("Connection Failed");
			e.printStackTrace();
		} finally {
			// STEP 6 ---> Close the resources
			if (rs != null)
				rs.close();

			if (st != null)
				st.close();

			if (conn != null)
				conn.close();

			System.out.println("Resources closed successfully");
		}

		
	}
}

import java.sql.*;
public class Week12_JDBC {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/testdb";
		String user = "root", pass = "password";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			try (Connection conn = DriverManager.getConnection(url, user, pass)) {
				// 12.1 Insert
				try (PreparedStatement ps = conn.prepareStatement("INSERT INTO students(name,marks) VALUES(?,?)")) {
					ps.setString(1, "Alice"); ps.setInt(2, 85); ps.executeUpdate();
					System.out.println("Inserted record");
				}
				// 12.2 Update
				try (PreparedStatement ps = conn.prepareStatement("UPDATE students SET marks = ? WHERE name = ?")) {
					ps.setInt(1, 90); ps.setString(2, "Alice"); ps.executeUpdate();
					System.out.println("Updated record");
				}
				// 12.3 Delete
				try (PreparedStatement ps = conn.prepareStatement("DELETE FROM students WHERE name = ?")) {
					ps.setString(1, "Alice"); ps.executeUpdate();
					System.out.println("Deleted record");
				}
			}
		} catch (ClassNotFoundException cnf) {
			System.out.println("JDBC Driver not found");
		} catch (SQLException se) {
			System.out.println("SQL error: " + se.getMessage());
		}
	}
}

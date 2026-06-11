package bank.util;

public class ConnectionUtil {
	public static Connection getDbConnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mit","root","root");
			
		System.out.println("---Connected with db------");
		
		}
	}
}

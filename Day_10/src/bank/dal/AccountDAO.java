package bank.dal;
import java.sql.Connection;

public class AccountDAO {
	
	private Connection con;
	public AccountDAO() throws Exception {
		con = ConnectionUtil.getDbConnection();
		System.out.println("----inside AccountDAO -----obj created-----");
	}
	
	
	public void getAllActs()
	//this class is used for performing all CRUD operations on Account table
	//  methods used
	// insert method
	//update method
	//delete method

	
}

package bank.dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import bank.util.ConnectionUtil;

/** Small alternate-package example that shares the main account schema and connection settings. */
public class AccountDAO {
    public void getAllActs() {
        String sql = "SELECT acc_no, name, balance FROM account ORDER BY acc_no";
        try (Connection connection = ConnectionUtil.getDbConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                System.out.printf("%d %s %.2f%n", results.getInt("acc_no"),
                        results.getString("name"), results.getDouble("balance"));
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Unable to list accounts", ex);
        }
    }
}

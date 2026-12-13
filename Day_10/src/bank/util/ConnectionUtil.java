package bank.util;

import java.sql.Connection;
import java.sql.SQLException;

public final class ConnectionUtil {
    private ConnectionUtil() {
    }

    public static Connection getDbConnection() throws SQLException {
        return com.bank.util.ConnectionUtil.getConnection();
    }
}

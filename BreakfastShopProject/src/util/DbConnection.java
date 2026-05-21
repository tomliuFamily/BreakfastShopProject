
package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {

    public static Connection getDb() {

        Connection conn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/breakfast_shop?serverTimezone=Asia/Taipei",
                "root",
                "1234"
            );

        } catch(Exception e) {
            e.printStackTrace();
        }

        return conn;
    }
}

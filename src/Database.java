import java.sql.*;
import java.util.Scanner;


public class Database {
    static final String URL =
            "";

    static final String USER = "";
    static final String PASSWORD = "";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

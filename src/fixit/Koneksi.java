package fixit;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    private static final String URL  = "jdbc:mysql://localhost:3306/fixit";
    private static final String USER = "root";
    private static final String PASS = "";   // isi jika MySQL memakai password

    public static Connection getKoneksi() throws SQLException {
        try {
            Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL belum ditambahkan ke Libraries.");
        }
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
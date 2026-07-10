package bank_sampah;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection connect() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bank_sampah",
                    "root",
                    ""
            );

            System.out.println("Koneksi berhasil ke database: bank_sampah");

            return conn;

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }
}
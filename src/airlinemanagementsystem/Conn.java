package airlinemanagementsystem;

import java.sql.*;

public class Conn {

    public Connection con;
    public Statement s;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/airlinemanagementsystem",
                "root",
                "rabi@2004"   // 🔥 put password if you have one
            );

            s = con.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;

import java.sql.*;
import javax.swing.*;
import java.awt.*;
import com.mysql.jdbc.Driver;



public class connect {
    public static final String url="jdbc:mysql://localhost:3306/waimaidb?&useSSL=false&serverTimezone=UTC";

    public static final String user ="root";
    public static final String password="yhl84939003";
    static {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

        }catch (ClassNotFoundException cne){
            cne.printStackTrace();
        }

    }
    public static Connection getConn() {


        Connection conn =null;

        try {

            conn= DriverManager.getConnection(url, user, password);
            System.out.println("连接成功");
        } catch (SQLException e) {
            e.printStackTrace();
        }return conn;
    }

    public static void close(Connection conn,PreparedStatement pst) {
        try {
            //关闭数据库
            conn.close();
            pst.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }


    }

}

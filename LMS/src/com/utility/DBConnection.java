package com.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    static Connection con;
    public static Connection dbConnect() {
        // Step 1 : Loading the driver
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            IO.println("Driver issue : " + e.getMessage());
            return null;
        }
        // Step 2 : Establishing the Connection
      try {
          con=DriverManager.getConnection("jdbc:mysql://localhost:3306/java_foundation",
                  "root",
                  "Sanjusamson@11");
           IO.println("Connection Established");
           return con;
      }catch(SQLException e){
          IO.println("Connection Issue :" + e.getMessage());
          return null;
      }

    }
  // Step 3 : Closing the Connection
    public static void dbClose(){
        try {
            if (!con.isClosed()) con.close();
            IO.println("DBConnection Closed");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
  // Main Class
        void main(){
            Connection con =DBConnection.dbConnect();

            DBConnection.dbClose();
        }


    }


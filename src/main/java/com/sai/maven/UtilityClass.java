package com.sai.maven;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import static java.sql.Connection.*;

public class UtilityClass {
    public static Connection conn (){
     try{
         Class.forName("com.mysql.cj.jdbc.Driver");
        String url="jdbc:mysql://localhost:3306/sai";
        String username="root";
        String password="Sai@9000839260";
        return DriverManager.getConnection(url,username,password);
     }
       catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
         throw new RuntimeException(e);
     }



    }
    public static void closeconnection(Connection connection,PreparedStatement prepst){
        try {


            connection.close();
            prepst.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


//    public static Connection close(){
//        return close();
//    }


}

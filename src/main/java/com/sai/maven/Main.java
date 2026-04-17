package com.sai.maven;
import java.sql.*;
import java.io.*;
import java.util.Scanner;
import java.sql.Connection;

import static com.sai.maven.UtilityClass.closeconnection;

class Main {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {

        Connection con=null;
       con = UtilityClass.conn();
        String sql="INSERT INTO student values (?,?)";
        PreparedStatement pres= con.prepareStatement(sql);
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the id :");
        int id =sc.nextInt();
        System.out.println("Enter the name");
        String name=sc.next();
        pres.setInt(1,id);
        pres.setString(2,name);

   boolean rs= pres.execute();
//      while(rs.next()) {
//          System.out.println(rs.getInt(1) + " " + rs.getString(2));
//      }
        if(rs){
            ResultSet s= pres.getResultSet();
            while (s.next())
            System.out.println(s.getInt("id")+" "+s.getString("sname"));
        }

        else {
            System.out.println("1 row is effected");
        }


       closeconnection(con,pres);

      }

}
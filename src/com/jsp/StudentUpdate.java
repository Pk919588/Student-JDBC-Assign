package com.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentUpdate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			//1.Load Driver
			Class.forName("org.postgresql.Driver");
			
			//2. Create Connection
			String url = "jdbc:postgresql://localhost:5432/m1jdbc";
            String username = "postgres";
            String password = "root";
            
            Connection connection = DriverManager.getConnection(url, username, password);
            
            //3.Create statement
            Statement statement = connection.createStatement();
            
            //4.SQL Query
            String query=
//            "UPDATE student Set name='a' ;";
//            "update student set name='Simmi' where id=2;";
//            "update student set name='priya' where id=3;";
//              "update student set name='harshani' where id=4;";
              "update student set name='Sarvani' where id=6;";
            
            //5. Execute qeury
            int i=statement.executeUpdate(query);
            System.out.println(i);
            
         // 6. Close connection
            statement.close();
            connection.close();
            System.out.println(connection);

			
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
			
		}catch(SQLException e) {
			e.printStackTrace();
		}

	}

}

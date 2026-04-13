package com.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentDelete {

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
            
            //3. Create Statement
            Statement statement = connection.createStatement();
            
            //4.SQL Query
            String query=
//            "DELETE FROM student WHERE id=5;";
            "Delete from student where id=1;";
            
            //5.Execute query
            statement.execute(query);
            
            //6.Close connection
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

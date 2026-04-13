package com.jsp;

import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentReadData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			//1. Load Driver
			Class.forName("org.postgresql.Driver");
			
			//2.Create connection
			String url = "jdbc:postgresql://localhost:5432/m1jdbc";
            String username = "postgres";
            String password = "root";
            
            Connection connection = DriverManager.getConnection(url, username, password);
            
            //3. Create statment
            Statement statement = connection.createStatement();
            
            //4. SQL Query
            String query = "SELECT * FROM student";
 
            
            //5. Execute Query
            ResultSet rs = statement.executeQuery(query);
            System.out.println("Query executed");
            
         // 6. Process Result
            while (rs.next()) {
                int id = rs.getInt("id");          // column name
                String name = rs.getString("name");
                System.out.println("ID: " + id + ", Name: " + name );
            }
 
            
            //7.Close connection
            rs.close();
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

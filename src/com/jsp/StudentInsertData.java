package com.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentInsertData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			//1. Load Driver
			Class.forName("org.postgresql.Driver");
			
			//2. Create connection
			String url = "jdbc:postgresql://localhost:5432/m1jdbc";
            String username = "postgres";
            String password = "root";
            
            Connection connection = DriverManager.getConnection(url, username, password);
            
            //3.Create Statement
            Statement statement = connection.createStatement();
            
            //4.SQL Query
            String query=
//          "insert into student values(1, 'harshini');";
//          "insert into student values(2, 'pradeep');";
//          "insert into student values(3,'vicky');";
//            "insert into student values(5,'aryan');";
            "insert into student values(6,'aryan');";
            
            
            //5. Execute Query
            statement.execute(query);
            
            System.out.println("Inseting a data in student table");
            
            //6.Close connection
            statement.close();
            connection.close();
            System.out.println(connection);
            
			
		}catch(ClassNotFoundException e){
			e.printStackTrace();
			
		}catch(SQLException e) {
			e.printStackTrace();
		}

	}

}

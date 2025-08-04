package nceh.lmsprj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import nceh.utilities.MySqlConnection;

public class lib {
	Scanner sc = new Scanner(System.in);
	void addbook() throws ClassNotFoundException, SQLException 
	{
		Connection conn = MySqlConnection.getConnection();
		String sqlinsert="insert into library values(?,?,?)";
		System.out.println("Connected");
		System.out.println("Enter the number of Books");
		int n = sc.nextInt();
		for (int i =1;i<=n ;i++) {
			System.out.println("enter the book id");
			int id = sc.nextInt();
			System.out.println("Enter the book Title");
			String title=sc.next();
			System.out.println("Enter the Author Name");
			String author =sc.next();
			
			PreparedStatement st =conn.prepareStatement(sqlinsert);
			st.setInt(1,id);
			st.setString(2,title);
			st.setString(3,author);
			st.executeUpdate();
		}
		}
		
	}
	


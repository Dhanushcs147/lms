package nceh.lmsprj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import nceh.utilities.MySqlConnection;

public interface Libsevice {
	
	static Scanner sc = new Scanner(System.in);
	static void add() throws ClassNotFoundException, SQLException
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
		static void delete() throws ClassNotFoundException, SQLException {
			Connection con = MySqlConnection.getConnection();
			String deletesql="delete from library where bookid=?";
			PreparedStatement stq=con.prepareStatement(deletesql);
			System.out.println("Enter the book id");
			int bkid=sc.nextInt();
			stq.setInt(1, bkid);
			stq.executeUpdate();
			System.out.println("Succesfully deleted");
            
	}
		static void search() throws ClassNotFoundException, SQLException {
			Connection con1 = MySqlConnection.getConnection();
			String searchsql="select * from library where bookid=?";
			PreparedStatement stq1=con1.prepareStatement(searchsql);
			System.out.println("Enter the book id");
			int bkid=sc.nextInt();
			stq1.setInt(1, bkid);
			ResultSet res=stq1.executeQuery();
            while(res.next())
            {
            	System.out.println(res.getString(2));
            }
			
	}

}

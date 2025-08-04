package nceh.lmsprj;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

import nceh.utilities.MySqlConnection;


public class App 
{

    public static void main( String[] args ) throws ClassNotFoundException, SQLException
    {
	{
		Connection conn = MySqlConnection.getConnection();
		Libsevice lms1 = new Libsevice() {
			
		};
		Scanner in=new Scanner(System.in);
		while(true)
		{
			System.out.println("\n1 Add Book");
			System.out.println("2 Remove Book By Id");
			System.out.println("3 Search Book By Id");
			System.out.println("Enter your choice");
			int ch = in.nextInt();
			in.nextLine();
			switch(ch)
			{
			case 1:
			{
				Libsevice.add();
				break;
			}
			case 2:
			{
				Libsevice.delete();
				break;
			}
			case 3:
			{
				Libsevice.search();
				break;
			}
			
    }
    }
    }
}
}

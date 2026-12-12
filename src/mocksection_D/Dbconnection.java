package mocksection_D;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Dbconnection {

	public Connection dbconnection() {
		Connection con=null;
		try {
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/students", "root","root");
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return con;
	}
	String select="select * from sample";
	public void select(Connection con) {
		try {
			Statement st=con.createStatement();
			ResultSet row=st.executeQuery(select);
			while(row.next()) {
				System.out.println("Student id:"+row.getInt("eid")+"  Student name: "+row.getString("ename")+
						"  Student mobileno:"+row.getLong("emobile")+"  Student mailid:"+row.getString("egmail"));
				
			}
			
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		
	}
	
	public static void main(String args[]) {
		Dbconnection dbcon=new Dbconnection();
		Connection con=dbcon.dbconnection();
		dbcon.select(con);
		
	}
}

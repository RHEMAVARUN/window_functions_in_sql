package cse;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
public class students 
{
	public static void main(String[] args) throws SQLException
	{
		//create();
		//insert();
		//read();
	      drop();
  	}
	public static void create() throws SQLException
	{
		String url="jdbc:mysql://localhost:3306/mce";
		String un ="root";
		String pw="varun@2003";
		String q="create table students(name varchar(30),roll_no int)";
		Connection c=DriverManager.getConnection(url, un, pw);
		Statement s=c.createStatement();
		s.executeUpdate(q);
	}
	public static void insert() throws SQLException 
	{
		String url="jdbc:mysql://localhost:3306/mce";
		String un ="root";
		String pw="varun@2003";
		String q="insert into students values('varun',33)";
		Connection c=DriverManager.getConnection(url, un, pw);
		Statement s=c.createStatement();
		s.executeUpdate(q);
	}
	public static void read() throws SQLException
	{
		String url="jdbc:mysql://localhost:3306/mce";
		String un ="root";
		String pw="varun@2003";
		String q="select * from students";
		Connection c=DriverManager.getConnection(url, un, pw);
		Statement s=c.createStatement();
		ResultSet rs=s.executeQuery(q);
		while(rs.next())
		{
			String name =rs.getString("name");
			int roll_no = rs.getInt("roll_no");
			System.out.println(name + "\t" + roll_no);
		}	
	}
	public static void drop() throws SQLException 
	{
		String url="jdbc:mysql://localhost:3306/mce";
		String un ="root";
		String pw="varun@2003";
		String q="drop table students";
		Connection c=DriverManager.getConnection(url, un, pw);
		Statement s=c.createStatement();
		s.executeUpdate(q);
		System.out.println("executed succesfully");
	}
}

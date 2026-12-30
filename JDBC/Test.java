package jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Test {
	
	public static void create(Connection con) throws Exception
	{
		
		
		PreparedStatement ps = con.prepareStatement("create table Student(id int primary key, name varchar(50), rollno int)");
		
		ps.execute();
		
		System.out.println("\nTable created.");
	}
	
	public static void insert(Connection con, Scanner sc) throws Exception
	{
		int i;
		
		PreparedStatement ps = con.prepareStatement("insert into Student values(?,?,?)");
		
		System.out.println("Enter how many records do you want to enter:");
		int n = sc.nextInt();
		
		for( i=1; i<=n; i++)
		{
			System.out.println("\nEnter Student" + i + " details-\n");
			System.out.println("Enter id:");
			int id = sc.nextInt();
			
			ps.setInt(1, id);
			
			
			System.out.println("Enter Name:");
			String name = sc.next() + sc.nextLine();
			
			ps.setString(2, name);
			
			System.out.println("Enter rollno:");
			int rollno = sc.nextInt();
			
			ps.setInt(3, rollno);
			
			ps.execute();
			
		}
		
		System.out.println("\n" + (i-1) + " rows affected.");
	}
	
	public static void view(Connection con, Scanner sc) throws Exception
	{
		
		PreparedStatement ps = con.prepareStatement("select * from Student where id=?");
		
		System.out.println("\nEnter id of student which do you want to view:");
		int id = sc.nextInt();
		
		ps.setInt(1, id);
		
		ResultSet rs = ps.executeQuery();
		
		if(rs.next())
		{
			System.out.println("\n---Student Details---");
			System.out.println("\nId     : " + rs.getInt(1));
			System.out.println("Name   : " + rs.getString(2));
			System.out.println("Rollno : " + rs.getInt(3));
		}
		else
		{
			System.out.println("\nNo student found with Id " + id);
		}
	}
	
	public static void delete(Connection con, Scanner sc) throws Exception
	{
		PreparedStatement ps = con.prepareStatement("delete from Student where id=?");
		
		System.out.println("\nEnter id of student which do you want to delete:");
		int id = sc.nextInt();
		
		ps.setInt(1, id);
		
		ps.execute();
		
		System.out.println("\nStudent " + id + " is deleted");
	}
	
	public static void update(Connection con, Scanner sc) throws Exception
	{

		PreparedStatement ps = con.prepareStatement("update Student set rollno=? where id=?");
		
		System.out.println("\nEnter id of student which do you want to update:");
		int id = sc.nextInt();
		
		System.out.println("\nEnter new rollno:");
		int rn = sc.nextInt();
		
		ps.setInt(1, rn);
		ps.setInt(2, id);
		
		ps.execute();
		
		System.out.println("\nRecord updated.");
		
	}
	
	
	public static void main(String[] args) throws Exception {
	
		Scanner sc = new Scanner(System.in);
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_crud","root","omkar8288@");
		
		while(true)
		{
			System.out.println("\n\n=====================================");
			System.out.println("	   JDBC CRUD OPERATIONS");
			System.out.println("=====================================");
			
			System.out.println("\n1.Create Table");
			System.out.println("2.Insert Data");
			System.out.println("3.View Data");
			System.out.println("4.Update Data");
			System.out.println("5.Delete Record");
			System.out.println("6.Exit");
			
			System.out.println("\nEnter your choice:");
		    
			switch(sc.nextInt())
			{
				case 1:
				{
					create(con);
					break;
				}
				
				case 2:
				{
					insert(con,sc);
					break;
				}
				
				case 3:
				{
					view(con,sc);
					break;
				}
				
				case 4:
				{
					update(con,sc);
					break;
				}
				
				case 5:
				{
					delete(con,sc);
					break;
				}
				
				case 6:
				{
					System.exit(1);
					
				}
			}
		}
	}

}

package Developer;

import java.util.Scanner;

import org.hibernate.Session;


public class Test implements Requirement{
	int n=0;
	
	
	public void insertData()
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("\n\n---Enter developer details---");
		
		System.out.println("Enter name:");
		String na = sc.next() + sc.nextLine();
		
		System.out.println("Enter salary");
		Float sa = sc.nextFloat();
		
		System.out.println("Enetr experience:");
		String ex = sc.next() + sc.nextLine();
		
		System.out.println("Enter company:");
		String ca = sc.next() + sc.nextLine();
		
		System.out.println("Enter designation:");
		String d = sc.next() + sc.nextLine();
		
		Session s = configuration.getSessionFactory().openSession();
		
		s.persist(new Data(na,  ex,  sa,  ca,  d));
		
		s.beginTransaction().commit();
		
		n++;
		
		System.out.println("\nNew developer added successfully.");
	}
	
	public void viewData()
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("\nEnter developer id, which do you want to view:");
		int id = sc.nextInt();
		
		Session s = configuration.getSessionFactory().openSession();
		Data d = s.get(Data.class, id);
		
		System.out.println("\n\n---Developer details---");
		
		System.out.println("\nId : " + d.id);
		System.out.println("\nName : " + d.name);
		System.out.println("\nSalary : " + d.salary);
		System.out.println("\nCompany : " + d.company);
		System.out.println("\nExperience : " + d.experience);
		System.out.println("\nDesignation : " + d.designation);
		
	}
	
	public void updateTable()
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("\nEnter developer id, which do you want to update developer:");
		int id = sc.nextInt();
		
		Session s =configuration.getSessionFactory().openSession();
		Data d = s.get(Data.class,id);
		
		System.out.println("Enter new name:");
		String na = sc.next() + sc.nextLine();
		
		System.out.println("Enter new salary:");
		float sa = sc.nextFloat();
		
		System.out.println("Enter new company:");
		String c = sc.next() + sc.nextLine();
		
		System.out.println("Enter new experience:");
		String ex = sc.next() + sc.nextLine();
		
		System.out.println("Enter new designation:");
		String de = sc.next() + sc.nextLine();
		
		
		d.name = na;
		d.salary = sa;
		d.company = c;
		d.designation = de;
		d.experience = ex;
		
		s.beginTransaction().commit();
		
		System.out.println("\nDeveloper new details updated successfully..");
	}
	
	public void deleteSingleDeveloper()
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("\nEnter developer id, which do you want to delete developer:");
		int id = sc.nextInt();
		
		Session s = configuration.getSessionFactory().openSession();
		Data d = s.get(Data.class,id);
		
		s.remove(d);
		
		s.beginTransaction().commit();
		
		n--;
		
		System.out.println("\nDeveloper deleted successfully.");
	}
	
	public void deleteAllDeveloper()
	{
		for(int i=1; i<=n; i++)
		{
			Session s = configuration.getSessionFactory().openSession();
			Data d = s.get(Data.class,i);
			
			s.remove(d);
			
			s.beginTransaction().commit();
		}
		
		System.out.println("\n\nAll developer deleted successfully..");
	}
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		Test t1 = new Test();
		
		while(true)
		{
			System.out.println("\n\n============================================");
			System.out.println("      Developer Management System");
			System.out.println("============================================");
			
			System.out.println("\n1.Insert Data");
			System.out.println("2.View Details");
			System.out.println("3.Update Data");
			System.out.println("4.Delete Developer");
			System.out.println("5.Delete All Developer");
			System.out.println("6.Exit");
			
			System.out.println("\nEnter your choice:");
			int ch = sc.nextInt();
			
			switch(ch)

			{
				case 1:
				{
					t1.insertData();
					break;
				}
				
				case 2:
				{
					t1.viewData();
					break;
				}
				
				case 3:
				{
					t1.updateTable();
					break;
				}
				
				case 4:
				{
					t1.deleteSingleDeveloper();
					break;
				}
				
				case 5:
				{
					t1.deleteAllDeveloper();
					break;
				}
				
				
				case 6:
				{
					System.out.println("\n\nThank you!!!");
					System.exit(1);
				}
				
				
				default:
				{
					System.out.println("\nInvalid choice, try again");
				}
			}
			
		}
	}


}

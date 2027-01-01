package OneToOne;


import java.util.Scanner;

import org.hibernate.Session;

public class Test {
	
	public void create(Session s)
	{
		
		Address a = new Address();
		a.setArea("Baner");
		a.setPin(411035);
		
		Student s1 = new Student();
		
		s1.setName("Omkar");
		s1.setRollno(102);
		s1.setAd(a);
		a.setSt(s1);
		
		s.persist(a);
		
		s.beginTransaction().commit();
		
		System.out.println("\nNew Student added successfully.");
	}
	
	public void display(Session s)
	{
		Address add = s.get(Address.class, 411045);
		
		System.out.println("\n---Student Details---");
		System.out.println("\nRollno : " + add.getSt().getRollno());
		System.out.println("Name : " + add.getSt().getName());
		System.out.println("Area : " + add.getArea());
		System.out.println("Pincode : " + add.getPin());
		
		
		
	}
	
	public void update(Session s)
	{
		Address add = s.get(Address.class, 411045);
		
		add.getSt().setName("Omkar");
		
		s.merge(add);
		
		s.beginTransaction().commit();
		
		System.out.println("\nStudent updated successfully.");
		
	}
	
	public void delete(Session s)
	{
		s.get(Address.class, 411045);
		
		s.remove(s.get(Address.class, 411045));
		
		s.beginTransaction().commit();
		
		System.out.println("\nStudent deleted successfully.");
	}
	
	
public static void main(String[] args) {
		
	Scanner sc = new Scanner(System.in);
	

	 Session s = config2.getSessionFactory().openSession();
	 
	 Test t1 = new Test();
	 while(true)
		{
			System.out.println("\n\n============================================");
			System.out.println("     CRUD OPERATIONS");
			System.out.println("============================================");
			
			System.out.println("\n1.Insert");
			System.out.println("2.Display");
			System.out.println("3.Update");
			System.out.println("4.Delete");
			System.out.println("5.Exit");
			
			System.out.println("\nEnter your choice:");
			int ch = sc.nextInt();
			
			switch(ch)

			{
				case 1:
				{
					t1.create(s);
					break;
				}
				
				case 2:
				{
					t1.display(s);
					break;
				}
				
				case 3:
				{
					t1.update(s);
					break;
				}
				
				case 4:
				{
					t1.delete(s);
					break;
				}
				
				case 5:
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

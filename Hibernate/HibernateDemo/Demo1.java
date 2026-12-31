package HibernateDemo;

import java.util.Scanner;

import org.hibernate.Session;

public class Demo1 {
	
	public void insertData(Scanner sc)
	{
		System.out.println("\n\n---Enter student details---");
		
		System.out.println("Enter name:");
		String na = sc.next() + sc.nextLine();
		
		System.out.println("Enter marks:");
		float ma = sc.nextFloat();
		
		Session s = HibernateConfiguration.getSessionFactory().openSession();
		s.persist(new Student(na,ma));
		s.beginTransaction().commit();
		
		System.out.println("\nNew student inserted successfully..");
	}
	
	public void viewData(Scanner sc)
	{
		System.out.println("\nEnter student rollno, which do you want to view:");
		int rn = sc.nextInt();
		
		Session s = HibernateConfiguration.getSessionFactory().openSession();
		Student st = s.get(Student.class, rn);
		
		System.out.println("\n\n---Student details---");
		
		System.out.println("\nRollno : " + st.rollno);
		System.out.println("\nName : " + st.name);
		System.out.println("\nMarks : " + st.marks);
		
	}
	
	public void update(Scanner sc)
	{
		System.out.println("\nEnter student rollno, which do you want to update student:");
		int rn = sc.nextInt();
		
		Session s = HibernateConfiguration.getSessionFactory().openSession();
		Student st = s.get(Student.class,rn);
		
		System.out.println("Enter new name:");
		String na = sc.next() + sc.nextLine();
		
		System.out.println("Enter new marks:");
		float ma = sc.nextFloat();
		
		st.name = na;
		st.marks = ma;
		
		s.merge(st);
		
		s.beginTransaction().commit();
		
		System.out.println("\nStudent updated successfully..");
	}
	
	public void delete(Scanner sc)
	{
		System.out.println("\nEnter student rollno, which do you want to delete student:");
		int rn = sc.nextInt();
		
		Session s = HibernateConfiguration.getSessionFactory().openSession();
		Student st = s.get(Student.class,rn);
		
		s.remove(st);
		
		s.beginTransaction().commit();
		
		System.out.println("\nStudent deleted successfully");
	}
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		Demo1 d1 = new Demo1();
		
		while(true)
		{
			System.out.println("\n\n============================================");
			System.out.println("     CRUD OPERATIONS");
			System.out.println("============================================");
			
			System.out.println("\n1.Insert");
			System.out.println("2.View");
			System.out.println("3.Update");
			System.out.println("4.Delete");
			System.out.println("5.Exit");
			
			System.out.println("\nEnter your choice:");
			int ch = sc.nextInt();
			
			switch(ch)

			{
				case 1:
				{
					d1.insertData(sc);
					break;
				}
				
				case 2:
				{
					d1.viewData(sc);
					break;
				}
				
				case 3:
				{
					d1.update(sc);
					break;
				}
				
				case 4:
				{
					d1.delete(sc);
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

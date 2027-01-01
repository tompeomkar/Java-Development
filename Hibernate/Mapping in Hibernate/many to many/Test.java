import java.util.Iterator;
import java.util.Scanner;

import org.hibernate.Session;

import manytomany.com.Config;
import manytomany.com.Course;
import manytomany.com.Student;

public class Test {
	
	public static void insert()
	{
		Session s  = Config.getSessionFactory().openSession();
		
		Course c1 = new Course();
		Course c2 = new Course();
		Course c3 = new Course();
		
		c1.setCid(101);
		c1.setCname("Java");
		c1.setDuration(2.5f);
		
		c2.setCid(102);
		c2.setCname("Python");
		c2.setDuration(2.5f);
		
		c3.setCid(103);
		c3.setCname("aids");
		c3.setDuration(3.5f);
		
		Student s1 = new Student();
		Student s2 = new Student();
		
		s1.setRollno(13);
		s1.setName("CCC");
		s1.getCourse().add(c2);
		s1.getCourse().add(c1);
		
		s2.setRollno(14);
		s2.setName("DDDD");
		s2.getCourse().add(c2);
		s2.getCourse().add(c3);
		
		c1.getStudent().add(s1);
		c2.getStudent().add(s1);
		c2.getStudent().add(s2);
		c3.getStudent().add(s2);
		
		
		s.persist(s1);
		s.persist(s2);
		
		s.beginTransaction().commit();
		
		
		System.out.println("\nData inserted successfully.");
	}
	
	public static void view()
	{
		Session s  = Config.getSessionFactory().openSession();
		
		Course c = s.get(Course.class, 102);
		
		System.out.println("\n---Course Details---");
		
		System.out.println("Id : " + c.getCid());
		System.out.println("Course Name : " + c.getCname());
		System.out.println("Duration : " + c.getDuration());
		
		System.out.println("\n---Student Details---");
		
		for(Student st : c.getStudent())
		{
			System.out.println("\n\nName : " + st.getName());
			System.out.println("Rollno : " + st.getRollno());
		}
		
		
	}
	
	public static void update()
	{
		
		Scanner sc = new Scanner(System.in);
		
		Session s  = Config.getSessionFactory().openSession();
		
		Student st = s.get(Student.class, 11);
		
		System.out.println("\nEnter new course name:");
		String na = sc.next() + sc.nextLine();
		
		for(Course c : st.getCourse())
		{
			if(c.getCid()==101)
			{
				c.setCname(na);
				break;
			}
		}
		
		s.beginTransaction().commit();
		
		System.out.println("\n\nUpdated successfully.");
	}
	
	public static void delete()
	{
		Scanner sc = new Scanner(System.in);
		
		Session s  = Config.getSessionFactory().openSession();
		
		System.out.println("\nEnter course id ,which do you want to delete:");
		int cid = sc.nextInt();
		
		Student st = s.get(Student.class,13);
		
		//st.getCourse().removeIf(x -> x.getCid() == cid);
		
		Iterator <Course> itr = st.getCourse().iterator();
		
		while(itr.hasNext())
		{
			Course c = itr.next();
			
			if(c.getCid() == cid)
			{
				itr.remove();
				s.remove(c);
				break;
			}
		}
		
	    s.beginTransaction().commit();
	    
	    System.out.println("\nRecord deleted.");
	}
	
	public static void main(String[] args) {
		
		//insert();
		
		//view();
		//update();
		
		//delete();
		
		
		
	}

}

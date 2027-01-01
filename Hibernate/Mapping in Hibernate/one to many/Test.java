package onedirection;

import java.util.Iterator;

import org.hibernate.Session;

public class Test {
	
	public void insert()
	{

		Student s3 = new Student();
		Student s4 = new Student();
		
		
		Course c1 = new Course();
		
	c1.setCid(2);
//		c1.setCname("Python");
//		c1.setDuration(2.5f);
		
		s3.setId(105);
		s3.setMarks(88);
		s3.setName("AAA");
		
		s4.setId(106);
		s4.setMarks(98);
		s4.setName("BBB");
		
		c1.getSt().add(s3);
		c1.getSt().add(s4);
		
		
		Session s = Config.getSessionFactory().openSession();
		s.persist(c1);
		
		s.beginTransaction().commit();
	}
	
	public void display()
	{
		Session s = Config.getSessionFactory().openSession();
		
		Course c = s.get(Course.class, 2);
		
	System.out.println("Course id : " + c.getCid());
	System.out.println("Course Name : " + c.getCname());
	System.out.println("Duration : " + c.getDuration());
	
	System.out.println("\nStudent details-");
	
	for(Student st : c.getSt())
	{
		System.out.println("\nId : " + st.getId());
		System.out.println("Name : " + st.getName());
		System.out.println("marks : " + st.getMarks());
	}
	
				
		
	}
	
	public void update()
	{
		Session s = Config.getSessionFactory().openSession();
		Course c = s.get(Course.class, 1);
		
		for(Student st : c.getSt())
		{
			if(st.getId() == 102)
			{
				st.setMarks(75.34f);
				
				
				break;
			}
		}
		
		s.beginTransaction().commit();
	}
	
	public void delete()
	{
		Session s = Config.getSessionFactory().openSession();
		Course c = s.get(Course.class, 2);
		
		//Iterator <Student> itr = c.getSt().iterator();
		c.getSt().removeIf(x -> x.getId() == 105);
		
		/*while(itr.hasNext())
		{
			Student st = itr.next();
			
			if(st.getId() == 104)
			{
				itr.remove();
				//s.remove(st);
				break;
			}
		}*/
		
		
		
		s.beginTransaction().commit();
		
		System.out.println("\nStudent deleted successfully..");
	}
	
	public static void main(String[] args) {
		
		Test t1 = new Test();
		
		//t1.insert();
		
		//t1.display();
		//t1.update();
		t1.delete();
		
	}

}

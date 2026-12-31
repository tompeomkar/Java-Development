package EcommerceSystem;

import java.util.Scanner;

import org.hibernate.Session;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Ecoomerce_Product")
public class Product {
	@Id
	@Column(name="productId")
	int id;
	
	@Column(name="productName")
	String name;
	
	String brand;
	String category;
	float price;
	
	@Column(name="stockQuantity")
	int quantity;
	String description;
	
	public Product(int i,String na, String br,String ca,float pr,int q,String des)
	{
		id = i;
		name = na;
		brand = br;
		category = ca;
		price = pr;
		quantity = q;
		description = des;
	}
	
	public Product()
	{
		
	}
	
	
	//create
	public void create(Session s, Scanner sc,int nn)
	{
	   System.out.println("\nEnter how many product do you want to enter:");
	   int n = sc.nextInt();
	   
	   System.out.println("\n---Enter Product Details---");
	   
	   for(int i=0; i<n; i++)
	   {
		 System.out.println("Enter id:");
		 id = sc.nextInt();
		 
		 System.out.println("Enter name:");
		  name = sc.next() + sc.nextLine();
		  
		  System.out.println("Enter brand:");
		  brand = sc.next() + sc.nextLine();
		  
		  System.out.println("Enter category:");
		  category = sc.next() + sc.nextLine();
		  
		  System.out.println("Enter price:");
		  price = sc.nextFloat();
		  
		  System.out.println("Enter quantity:");
		  quantity = sc.nextInt();
		  
		  System.out.println("Enter desscription:");
		  description = sc.next() + sc.nextLine();
		  
		  s.persist(new Product(id,name,brand,category,price,quantity,description));
		  
		  s.beginTransaction().commit();
		 
		 System.out.println("\nProduct" + id + " added successfully.");
		 
		 nn++;
		  
	   }
	}
	
	public void viewProductDetail(Session s, Scanner sc)
	{
		System.out.println("Enter product id which do you want to view:");
		int i = sc.nextInt();
		
		Product p1 = s.get(Product.class, i);
		
		System.out.println("\n---Product Details---");
		
		System.out.println("\nId : " + p1.id);
		System.out.println("\nName : " + p1.name);
		System.out.println("\nBrand : " + p1.brand);
		System.out.println("\nCategory : " + p1.category);
		System.out.println("\nPrice : " + p1.price);
		System.out.println("\nQuantity : " + p1.quantity);
		System.out.println("\nDesscription : " + p1.description);
		
	}
	
	public void updateData(Session s, Scanner sc)
	{
		System.out.println("Enter product id which do you want to view:");
		int i = sc.nextInt();
		
		Product p1 = s.get(Product.class, i);
		 
		 System.out.println("Enter name:");
		 String na = sc.next() + sc.nextLine();
		  
		  System.out.println("Enter brand:");
		  String br = sc.next() + sc.nextLine();
		  
		  System.out.println("Enter category:");
		  String ca = sc.next() + sc.nextLine();
		  
		  System.out.println("Enter price:");
		  float p = sc.nextFloat();
		  
		  System.out.println("Enter quantity:");
		  int qua = sc.nextInt();
		  
		  System.out.println("Enter desscription:");
		  String d = sc.next() + sc.nextLine();
		  
		  p1.name=na;
		  p1.brand=br;
		  p1.category=ca;
		  p1.price=p;
		  p1.quantity=qua;
		  p1.description=d;
		  
		  s.merge(p1);
		  
		  s.beginTransaction().commit();
		 
		 System.out.println("\nProduct " + id + " updated successfully.");
		
		
	}
	
	public void deleteSingleProduct(Session s,Scanner sc,int n)
	{
		System.out.println("Enter product id which do you want to delete:");
		int i = sc.nextInt();
		
		s.remove(s.get(Product.class, i));
		
		s.beginTransaction().commit();
		
		System.out.println("\nProduct " + i + " deleted successfully.");
		n--;
		
	}
	
	public void deleteAllProducts(Session s,Scanner sc,int n)
	{
		for(int i=0; i<n; i++)
		{
			s.remove(s.get(Product.class, id));
			s.beginTransaction().commit();
		}
		
		System.out.println("\nAll products deleted successfully.");
	}

}

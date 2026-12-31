package EcommerceSystem;

import org.hibernate.Session;
import java.util.Scanner;

public class Test {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Session s = config.getSessionFactory().openSession();
		
		Product d1 = new Product();
		int n=0;
		
		while(true)
		{
			System.out.println("\n\n============================================");
			System.out.println("      Eccomerce Product Inventory System");
			System.out.println("============================================");
			
			System.out.println("\n1.Insert Products");
			System.out.println("2.View Product Details");
			System.out.println("3.Update Product");
			System.out.println("4.Delete Single Product");
			System.out.println("5.Delete All Products");
			System.out.println("6.Exit");
			
			System.out.println("\nEnter your choice:");
			int ch = sc.nextInt();
			
			switch(ch)

			{
				case 1:
				{
					d1.create(s,sc,n);
					break;
				}
				
				case 2:
				{
					d1.viewProductDetail(s,sc);
					break;
				}
				
				case 3:
				{
					d1.updateData(s,sc);
					break;
				}
				
				case 4:
				{
					d1.deleteSingleProduct(s,sc,n);
					break;
				}
				
				case 5:
				{
					d1.deleteAllProducts(s,sc,n);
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

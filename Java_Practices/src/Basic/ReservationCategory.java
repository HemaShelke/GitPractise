package Basic;

import java.util.Scanner;

public class ReservationCategory {

	public static void main(String[] args) {
	
				String Category;
				Scanner sc= new Scanner(System.in);
				System.out.println("Please Enter your Category");
				Category=sc.next();
				
				
				if (Category.equals("SC"))
				{
					System.out.println("You belong to the SC category. 15% reservation applicable.");
				}			
				else if (Category.equals("ST"))
				{
					System.out.println("You belong to the ST category. 7% reservation applicable.");
				}		
				else if (Category.equals("Open"))
				{
					System.out.println("You belong to the Open category. 51% reservation applicable.");
				}		
				else if (Category.equals("OBC"))
				{
					System.out.println("You belong to the OBC category. 19% reservation applicable.");
				}		
				
				else if (Category.equals("NT"))
				{
					System.out.println("You belong to the NT category. 8% reservation applicable.");
				}
				else 
				{
					System.out.println("Please enter the correct category name");
				}	
	
				
		
		
	}

}

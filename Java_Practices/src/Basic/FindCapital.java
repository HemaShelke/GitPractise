package Basic;

import java.util.Scanner;

public class FindCapital {

	public static void main(String[] args) {

		String statename;
		Scanner sc= new Scanner(System.in);
		System.out.println("Please Enter your state:");
		statename=sc.next();
		
		if (statename.equals("Maharashtra"))
		{
			System.out.println("Capital is Mumbai");
		}			
		else if (statename.equals("Goa"))
		{
			System.out.println("Capital is Panaji");
		}		
		else if (statename.equals("Punjab"))
		{
			System.out.println("Capital is Chandigarh");
		}		
		else if (statename.equals("Bihar"))
		{
			System.out.println("Capital is Patna");
		}		
		else 
		{
			System.out.println("Please enter the correct state name");
		}	
	}
}

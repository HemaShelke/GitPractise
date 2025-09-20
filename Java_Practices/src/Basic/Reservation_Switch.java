package Basic;

import java.util.Scanner;

public class Reservation_Switch {
	 public static void main(String[] args) {	
	String Category;
	Scanner sc= new Scanner(System.in);
	 System.out.println("Please Enter your Category");
	Category=sc.next();
	
	switch(Category)
	{
	case "SC":
    	 System.out.println("15% reservation applicable");
    	 break;
			
    	 case "ST":
	
		System.out.println(" 7% reservation applicable");
		 break;	
		 
      	case "Open":
	System.out.println("51% reservation applicable");
		 break;
			
      	case "OBC":
	
		System.out.println(" 19% reservation applicable.");
	 break;		
	
      	case "NT":
	
		System.out.println("8% reservation applicable.");
		 break;
	
	default:
	{
		System.out.println("Please enter the correct category name");
	}	
	}
}
}

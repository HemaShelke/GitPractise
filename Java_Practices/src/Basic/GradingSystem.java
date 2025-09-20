package Basic;

import java.util.Scanner;

public class GradingSystem
{

	public static void main(String[] args) {
	int per;
	Scanner sc=new Scanner (System.in);
	System.out.println("Please enter your percentage");
	per=sc.nextInt();
	
	if (per>0 && per<35)
		{
			System.out.println("You are failed");
		}
	else if (per>=35 && per<60)
		{
			System.out.println("You are passed with second class");
		}
			
	else if (per>=60 && per<75)
		{
			System.out.println("You are passed with first class");
		}
		
	else if (per>=75 && per<100)
		{
			System.out.println("Passes with Distination");
		}	
	
	else 
		{
		System.out.println("Please enter correct percentage");	
		}

}
}
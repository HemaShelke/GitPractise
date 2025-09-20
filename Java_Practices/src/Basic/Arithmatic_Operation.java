package Basic;

public class Arithmatic_Operation {
	static int number1=400;
	static int number2=200;	
	static int sum;
	static int substract;
	static int multiply;
	static int divide;
	public static void addition()
	{
		sum=number1+number2;
		System.out.println("Addition of Two Numbers:"+sum);
	}
	public static void substraction()
	{
		substract=number1-number2;
		System.out.println("Substraction of Two Numbers:"+substract);
	}
	public static void multiplication()
	{
		multiply=number1*number2;
		System.out.println("Multiplication of Two Numbers:"+multiply);
	}
	public static void division()
	{
		divide=number1/number2;
		System.out.println("Division of Two Numbers:"+divide);
	}
public static void main (String[] args)
{
	addition();
	substraction();
	multiplication();
	division();
}
}

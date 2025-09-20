package Basic;

public class StringOperations {

	public static void main(String[] args) 
	{
		String MyCountry="india";
		String FavCountry="india";
		String Country="USA";
	
		System.out.println(MyCountry.startsWith("i"));
		System.out.println(MyCountry.startsWith("I"));
		System.out.println(MyCountry.endsWith("ia"));
		
	    System.out.println(FavCountry.toUpperCase());
	    System.out.println(FavCountry.toLowerCase());
	    
	    
	    System.out.println(MyCountry.equals(FavCountry));
	    System.out.println(MyCountry.equals(Country));
	
	
	    System.out.println(MyCountry.length());
	    System.out.println(Country.length());
	    
	    System.out.println(Country.replace('U','M'));
	}

}

package Basic;

public class StudentInfo {
	String Name, Address;
	int RollNo;
	public static void main (String[] args)
	{
		StudentInfo stud1=new StudentInfo();
		stud1.RollNo=1;
		stud1.Name="Kirti";
		stud1.Address="Latur";
		System.out.println("RollNo of Student is:" +stud1.RollNo);
		System.out.println("Name of Student is:" +stud1.Name);
		System.out.println("Address of Student is:" +stud1.Address);
		
		StudentInfo stud2=new StudentInfo();
		stud2.RollNo=2;
		stud2.Name="Bharat";
		stud2.Address="Nashik";
		System.out.println("RollNo of Student is:" +stud2.RollNo);
		System.out.println("Name of Student is:" +stud2.Name);
		System.out.println("Address of Student is:" +stud2.Address);
		
	}

}

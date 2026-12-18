import java.util.Scanner;
public class EmpSal 
{
	public static void main(String[] args)
	{
	    Scanner mp=new Scanner(System.in);	    System.out.print("Enter the employee name:");
	    String name=mp.nextLine();
	    System.out.print("Enter the employee  basic salary:₹");
	    Integer sal=mp.nextInt();
	    double  hra=sal*0.2; //0.2(by default double)  and for float 0.2f
	    double da=sal*0.1;
	    double gross_sal=sal+hra+da;
	    
	    System.out.println("------EMPLOYEE SALARY------");
	    System.out.println("Employee Name:"+name);
	    System.out.println("Basic Salary:₹"+sal);
	   System.out.println("House Rent Allowance:₹"+hra);
	   System.out.println("Dearness Allowance:₹"+da);
  	 System.out.println("Gross Salary:₹"+gross_sal);
	  mp.close();  
	}
}
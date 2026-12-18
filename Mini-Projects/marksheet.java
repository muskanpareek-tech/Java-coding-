import java.util.*;
public class mp
{
	public static void main(String[] args)
   {
	Scanner mp=new Scanner(System.in);
	String name;
	Integer rollno;
	Float dbms;
	Float java;
	Float net;
	Float cg;
	System.out.println("Student Marksheet Input");
	System.out.print("Student 's name:");
	name=mp.nextLine();
	System.out.print("Student 's roll no:");
	rollno=mp.nextInt();
	System.out.print("DBMS marks:");
	dbms=mp.nextFloat();
	while(dbms<0 || dbms>100)
	{
	  System.out.println("invalid input! out of range[0-100]");
	 System.out.print("DBMS marks:");
	dbms=mp.nextFloat(); 
	}
	
	System.out.print("Java  marks:");
	java=mp.nextFloat();
	while(java<0 || java>100)
	{
	  System.out.println("invalid input! out of range[0-100]");
	 System.out.print("Java marks:");
	java=mp.nextFloat(); 
	}
	
    System.out.print("Computer Networking marks:");
	net=mp.nextFloat();
		while(net<0 || net>100)
	{
	  System.out.println("invalid input! out of range[0-100]");
	 System.out.print("Computer Networking marks:");
	net=mp.nextFloat(); 
	}
	
	System.out.print("Computer Graphics marks:");
	cg=mp.nextFloat();
		while(cg<0 || cg>100)
	{
	  System.out.println("invalid input! out of range[0-100]");
	 System.out.print("Computer Graphics marks:");
	 cg=mp.nextFloat(); 
	}
	
	Float total=dbms+java+net+cg;
	Float percent=total/4;
    Character Grade;
    String result;
	 if(percent>75)  
	 {
	     Grade='A' ;  
	 } 	        
	 else if(percent>=60)  
	 {
	    Grade='B';
	 }
	else if(percent>=50)  
	 {
	     Grade='C';
	 }
	else if(percent>=40)  
	 {
	     Grade='D';
	 }
	 else
	 {   
	   Grade='E';
	  }
	 
	if(dbms>=40 && java>=40 && net>=40 && cg>=40)
	{
	   result ="PASS";
	 }
    else
    {
	   result ="FAIL";
    }
	System.out.println("+----------------------------------------------------------+");  
System.out.println("|                Government College Jodhpur                |");  

System.out.println("+----------------------------------------------------------+");  
System.out.printf("|Name=%-23s Rollno=%-22d|%n",name, rollno);  
System.out.println("+----------------+-------------+-------------+-------------+");
System.out.println("| Subject        | Minimum     | Maximum     | Obtained    |"
	);
System.out.println("+----------------+-------------+-------------+-------------+");
System.out.printf("| %-14s | %-11d | %-11d | %-11.0f |%n",
                  "DBMS", 40, 100, dbms);
System.out.printf("| %-14s | %-11d | %-11d | %-11.0f |%n",
                  "Java", 40, 100, java);
System.out.printf("| %-14s | %-11d | %-11d | %-11.0f |%n",
                  "Networking", 40, 100, net);
System.out.printf("| %-14s | %-11d | %-11d | %-11.0f |%n",
                  "Graphics", 40, 100, cg);
System.out.println("+----------------+-------------+-------------+-------------+");	
System.out.printf("|                                          Total=%-10.0f|%n", total);  
System.out.println("+----------------------------------------------------------+");
System.out.printf("|                                     Percentage=%-10.2f|%n", percent);
System.out.println("+----------------------------------------------------------+");	 
System.out.printf("|  Grade=%-22c Result=%-20s|%n",Grade, result);
System.out.println("+----------------------------------------------------------+");	 
if (result.equals("PASS"))
	{
	     System.out.println("|                promoted to 4th semester!                 |");   
	     System.out.println("+----------------------------------------------------------+");	  
 	}
			
	}
}
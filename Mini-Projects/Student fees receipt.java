import java.util.Scanner;
public class Fees_receipt
{
  public static void main(String[] args)
  {
     Scanner mp=new Scanner(System.in);
     System.out.print("Enter the student name:");
     String name=mp.nextLine();
     System.out.print("Enter the course name:");
    String course=mp.nextLine();
      System.out.print("Enter the Tuition fees:");
    Integer t_fee=mp.nextInt(); 
     System.out.print("Enter the Examination fees:");
   Integer e_fee=mp.nextInt(); 
       System.out.print("Enter the Library fees:");
    Integer l_fee=mp.nextInt(); 
  Integer total=t_fee + e_fee + l_fee;
    
 	System.out.println("+---------------------------------------------------------+");  
System.out.println("|                STUDENT FEES RECEIPT                     |");  

System.out.println("+---------------------------------------------------------+");  
System.out.printf("|Name=%-23s Course=%-21s|%n",name, course);  
System.out.println("+-------------+------------------+--------------+---------+");
System.out.println("|Tuition fees |Examination fees  |Library fees  |Total    |");
System.out.println("+-------------+------------------+--------------+---------+");
System.out.printf("| %-11d | %-16d | %-12d | %-6d  |%n",t_fee,e_fee,l_fee, total);
System.out.println("+-------------+------------------+--------------+---------+");
  mp.close();
   }
}
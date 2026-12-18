//program to understand exception handling:--->
import java.util.*;
public class Main 
{
	public static void main(String[] args)  //throws java.lang.Exception
{
	System.out.println("-----Exception Handling-----");
	Scanner sc=new Scanner(System.in);
	int num1=0;
	int num2=0;
	//user input 
	try
	{
	System.out.print("Enter the first number:");
	num1= sc.nextInt();
	System.out.print("Enter the second number:");
	num2= sc.nextInt();
	System.out.println("Addition ="+ (num1+num2));
	System.out.println("Subtraction ="+ (num2-num1));
	System.out.println("Multiplication ="+ (num1*num2));
	try{
	System.out.println("Division="+ (num2/num1));
	System.out.println("Modulus ="+ (num2%num1));
	}
	
	catch(Exception e)
	{
	   System.out.println("zero division error for division and modulus !!!");
	 }
}
	 catch(Exception e)
	{
	   System.out.println("Input Mismatch Datatype error");
	}
 sc.close();	
}
}
//arithmetic operations
import java.util.*; //Scanner class
public class Muskan
{
	public static void main(String[] args) 
	{ 
	 
	  //object creation
	    Scanner Muskan =new Scanner(System.in);
	    int num1=0;
	    int num2=0;
	    
	    //user input
	         //1st input 
	 	    System.out.print("enter the first number:");
	 	     while(!Muskan.hasNextInt())
	 	     {
	 	      Muskan.next();
	 	     System.out.println("invalid Data type! try again and insert integer type only");
	 	      System.out.println("press enter to continue...."); 
	 	    Muskan.nextLine();
             Muskan.nextLine();
	 	    System.out.print("\033[H\033[2J");              System.out.flush();
	 	    System.out.print("enter the first number:");
	 	     
	 	      num1=Muskan.nextInt();
	 	    //2nd input	
	 	   System.out.print("enter the second number:");
	 	      while(! Muskan.hasNextInt())
	 	   {
	 	     Muskan.next();
	 	     System.out.println("invalid Data type! try again and insert int data"); 
	 	      System.out.println("press enter to continue...."); 
	 	     Muskan.nextLine(); 
	 	     Muskan.nextLine();
	 	     System.out.print("\033[H\033[2J");              System.out.flush();
	 	     System.out.println("enter the first number: " + num1);
	 	     System.out.print("enter the second number:");
	 	   }
	 	     num2=Muskan.nextInt();
	 	   // arithmetic operation
	 	    int sum=num1+num2;
	 	    int sub=num2-num1;
	 	    int mul=num2*num1;
	 	    
	 	    // output
	 	    System.out.println(num1+"+"+num2+"="+sum); 
	 	    System.out.println(num2+"-"+num1+"="+sub); 
	 	    System.out.println(num1+"*"+num2+"="+mul);
	 	    //input validation for division 
	 	    if(num1!=0)
	 	    {
	 	    int div=num2/num1;
	 	    int mod=num2%num1;
	 	    System.out.println(num1+"/"+num2+"="+div);  
	 	    System.out.println(num1+"%"+num2+"="+mod);
	 	    }
	 	    else 
	 	    {
	 	    System.out. println("ERROR:denominator value is 0 , so division cannot be possible !!!");
        	}
	}
}
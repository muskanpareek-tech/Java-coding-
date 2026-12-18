import java.util.Scanner;
public class Electricitybill
{
	public static void main(String[] args)
	{
	Scanner mp=new Scanner(System.in);
     System.out.print("Enter the consumer name:");
     String c_name=mp.nextLine();
     System.out.print("Enter the consumer number:");
    String c_no=mp.nextLine();
   System.out.print("Enter the unit consumed:");
    Float unit=mp.nextFloat(); 
    Float bill=0.0f;
    if((unit>=0) && (unit<=100))
    {
        bill=unit*2;
	}
	else if((unit>=101)&&(unit<=200))
    {
        bill=((100*2)+(unit-100)*3);
	}
	else
    {
        bill=((100*2)+(100*3)+(unit-200)*5);
	 }
	 System.out.println("+-----------------------------------------------+");  
     System.out.println("|               ELECTRICITY BILL                |");  
     System.out.println("+-----------------------------------------------+"); 
 System.out.printf("|consumer number :%30s|%n",c_no);
  System.out.printf("|consumer name :%32s|%n",c_name);
   System.out.printf("|unit consumed :%32.2f|%n",unit);
   System.out.printf("|Electricity bill amount :%22.2f|%n",bill);
    System.out.println("+-----------------------------------------------+");
    mp.close();
  }	
}
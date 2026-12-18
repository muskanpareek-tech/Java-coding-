//bill management system
import java.util.Scanner;
public class Main {
public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.print("Enter the total no.of item:");
int itemcount=sc.nextInt(
);
String items[]=new String[itemcount];
double quantities[]=new double [itemcount];
String units[]=new String[itemcount];
double prices[]=new double[itemcount];
double amounts[]=new double[itemcount];
double grandtotal=0;
double bill=0;
sc.nextLine();
for(int i=0;i<itemcount;i++)	
{
System.out.println("--------ITEM "+(i+1)+"--------");
System.out.print("Enter item name:");
items[i]=sc.nextLine();				
System.out.print("Enter price per unit:₹");
prices[i]=sc.nextDouble();
System.out.print("Enter quantity with its unit(kg/litre/piece/pair):");
quantities[i]=sc.nextDouble();
units[i]=sc.next();
sc.nextLine();

amounts[i]=prices[i]*quantities[i];  
       grandtotal = grandtotal + amounts[i];  
    }  
    System.out.println("\n========== SHOPPING RECEIPT ==========");

System.out.println("Item\tQuantity\tPrice\t\tAmount");

for(int i=0; i<itemcount; i++)
{
System.out.println(items[i] + "\t"
+ quantities[i] + " " + units[i] + "     \t"+ "₹" + prices[i] + "/" + units[i] + "\t"+ "₹" +amounts[i]);
}
System.out.println("-------------------------");
System.out.println("total bill:"+grandtotal);
if(grandtotal>=2000)
{
double discount=(grandtotal*10)/100;
bill=grandtotal-discount;
System.out.println("discount:" +discount);
System.out.println("final bill amount:" +bill);
}
else
{
bill=grandtotal;
System.out.println("final bill amount:" +bill);
}
System.out.println("-------------------------");		
}
}
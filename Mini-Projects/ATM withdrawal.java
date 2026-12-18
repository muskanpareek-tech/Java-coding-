//ATM withdrawal program 
import java.util.Scanner;
public class Main {
	public static void main(String[] args) {
	 Scanner sc =new Scanner(System.in);	 System.out.print("Account Holder=");
	 String Acc_Holder=sc.nextLine();
	 System.out.print("Current Balance=");
	 double curr_bal=sc.nextDouble();
	 System.out.print("Amount Withdrawal=");
	 double Amt_withdraw=sc.nextDouble();
	 System.out.println("---------output----------");
if(Amt_withdraw <= 0)
{
    System.out.println("Invalid withdrawal amount");
}
else if(Amt_withdraw > curr_bal)
{
    System.out.println("Insufficient funds");
}
else
{
    System.out.println("Withdrawal successful");
    curr_bal = curr_bal - Amt_withdraw;
}
	      System.out.println("Account Holder: " + Acc_Holder);
	         System.out.println("now, the current balance="+curr_bal);	     	    
	}
}
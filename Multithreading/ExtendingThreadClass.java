import java.lang.*;
class MyThread extends Thread{
     // @override
      public  void  run(){
          System.out.println("Hello from child thread");
		for(int i=1;i<6;i++)
		{
		    System.out.print("Child: " + i);
		    try{
		   Thread.sleep(1000);
		    }
		    catch(InterruptedException e)
		    {
		       System.out.println("Thread Exception e");
		     }
		 }
		 System.out.println();
          }
}
public class Main {
	public static void main(String[] args){
		MyThread t1=new MyThread();
		t1.start();
	    try{
		t1.join();
		}
		catch(InterruptedException e)
		{
		   System.out.println("Thread Exception e");
		 }
	    System.out.println("Main Thread");
	    for(int i=1;i<6;i++)
		{
		    System.out.print("Main: " + i);
		    try{
		   Thread.sleep(1000);
		    }
		    catch(InterruptedException e)
		    {
		       System.out.println("Thread Exception e");
		     }
		 }
		 System.out.println();	
	}
}
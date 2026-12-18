import java.lang.*;
class MyTask implements Runnable{
      int count=0;
      public  void  run(){
          System.out.println(Thread.currentThread().getName());
          System.out.println("Hello from Runnable");
         increment();
                }
        synchronized void increment(){ 
		for(int i=0;i<10000;i++)
		{
		         count++;		          
		 }
		 System.out.println("Count= " +count);
		} 
}
public class Main {
	public static void main(String[] args){
		MyTask obj=new MyTask();
		Thread t1=new Thread(obj,"thread_1");
		Thread t2=new Thread(obj,"thread_2");
		try{
		t1.start();
		t2.start();
		t1.join();		
		t2.join();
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
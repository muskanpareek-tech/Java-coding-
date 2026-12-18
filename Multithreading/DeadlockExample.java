import java.lang.*;
class MyTask implements Runnable{
      public  void  run(){
          System.out.println("Hello from Runnable");
          if(Thread.currentThread().getName()=="thread_1")
          {
            System.out.println(Thread.currentThread().getName());
         synchronized(Main.A){
             System.out.println("T1 acquire A");
          synchronized (Main.B){
             System.out.println("T1 acquire B");
             }
          }
         }
          if(Thread.currentThread().getName()=="thread_2")
          {
            System.out.println();
            System.out.println(Thread.currentThread().getName());
         synchronized(Main.B){
             System.out.println("T2 acquire B");
          synchronized (Main.A){
             System.out.println("T2 acquire A");
             }
          }
        }
}
}
public class Main {
	
		static final Object A=new Object();
		static final Object B=new Object();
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
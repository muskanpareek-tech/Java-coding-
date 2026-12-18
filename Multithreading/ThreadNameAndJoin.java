public class Main {
	public static void main(String[] args)throws InterruptedException
	 {
		System.out.println(Thread.currentThread().getName());

Thread t1 = new Thread("FirstThread")
{
    public void run()
    {
        System.out.println(Thread.currentThread().getName());
    }
};
t1.start();
t1.join();
System.out.println(Thread.currentThread().getName());
	}
}
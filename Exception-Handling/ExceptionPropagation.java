public class Main {
	public static void main(String[] args) {
                try
		      {
		        	  method1(10,0);     
		       }
		      catch(ArithmeticException e)
		      {
		          System.out.println("invalid calculation");
		        }		       
		}
		static void method1(int x,int y)
		{
		    int a=x;
		    int b=y;
		    System.out.println("a="+a);
		    System.out.println("b="+b);
		    method2(a,b);		     		    
		 }
	    static void method2(int x ,int y) throws ArithmeticException 
		 {		   		   
		      int c=x/y;
		   System.out.println("a/b="+c);	 
		  }	
}
package multiThreadingJava;

class mythreads extends Thread
{
	@Override
	public void run() {
		try
		{
		   for(int ic=1;ic<=10;ic++)
		    {
			System.out.println("child thread bacha."+ic);
			Thread.sleep(1000);
		    }
		 }
		catch(InterruptedException irr)
		{
			
		}
	}
}

public class MultiplethreadExample {
	public static void main(String[] args) {
		mythreads m1=new mythreads();
		m1.start();
		
		try 
		{
		   for(int ir=1;ir<=10;ir++) 
		     {
			System.out.println("Parent thread.======="+ir);
			Thread.sleep(1000);
		     }
		
	    }
		catch(InterruptedException et)
		{
	    	
		}
		
	}
}

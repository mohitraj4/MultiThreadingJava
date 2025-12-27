package multiThreadingJava;
class myThread extends Thread
{
	public void run()
	{
	   for(int i=1;i<=10;i++)
	     {
		   System.out.println("Child class thread"+i); //cpu time handle by thread shedular in java
	     }
	}
}
public class ExampleThread {
	public static void main(String[] args)  {
		
		myThread t=new myThread();// Thread instantiation
		
		t.start(); //Starting a thread
		
		//at this line 2 threads are there
		
		for(int i=1;i<=10;i++)
	     {
		   System.out.println("Main class threadss"+i);
	     }
	
	
	
	}
	

}


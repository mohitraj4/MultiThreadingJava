package multiThreadingJava;
class instant extends Thread{
	//@Override
	public void fun() {
		try 
		{
		    for(int i=1;i<=10;i++) //Without Multiple thread Each task 
		      {                   //has taken 10 second to Complete.
			    System.out.println("Child thread"+i); 
			     Thread.sleep(1000);
		      }
		}
		catch(InterruptedException ie)
		{			
		}
	}	
}
public class MainMethodThreadOnlyWork {
	public static void main(String[] args) {
		instant i=new instant();
		i.fun();
		try  //Single thread has Completed work in 20 second
		{			
		   for(int i1=1;i1<=10;i1++)
		      {
			    System.out.println("Parent thread====="+i1);
			     Thread.sleep(1000);
		      }
		}
		catch(InterruptedException iu)
		{
			
		}
		
	}

}

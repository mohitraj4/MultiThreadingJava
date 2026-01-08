package multiThreadingJava;
class myThreadd extends Thread{
	@Override
	public void run() {
	   try 
		{
		    for(int i=1;i<=5;i++) 
		       {
			    System.out.println("I am feeling Lazy");
			     Thread.sleep(2000);
		       }
		}
		catch(InterruptedException e)
		{
			System.out.println("I got interrupted");
		}
	}
}
public class Method_Interrupt {
	public static void main(String[] args) throws InterruptedException {
		myThreadd mt=new myThreadd();
		mt.start();
		
		mt.interrupt();
		System.out.println("main ended");
	}

}

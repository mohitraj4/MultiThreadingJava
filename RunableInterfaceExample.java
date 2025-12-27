package multiThreadingJava;
class Abcd implements Runnable
{
	@Override
	public void run() {
		for(int j=10;j>=1;j--) {
			System.out.println("Runnable Interface.."+j);
		}
	}	
}
public class RunableInterfaceExample {
	public static void main(String[] args) {
		Abcd a=new Abcd ();
		Thread t=new Thread(a);
		t.start();
		
		try {
		for(int j=10;j>=1;j--) {
			System.out.println("Main thread======"+j);
			Thread.sleep(1000);
		}
		}
		catch(InterruptedException ie) {
			
		}
	}

}

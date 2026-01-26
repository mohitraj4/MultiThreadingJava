package multiThreading_Part_2;
class Display2
{
	public void  wish(String name) {
		;;;;;;;;;;;;//One-Lakh lines of code
		
		synchronized(this) {
			System.out.println("Thread which is getting the Lock is => " + Thread.currentThread().getName());
			for(int i=1;i<=5;i++) {
				System.out.print("Good Morning:");
				try {
					Thread.sleep(2000);
				}
				catch(Exception e) {
					
				}
				System.out.println(name);
				
			}
			System.out.println("Thread is now releasing the Lock is => " + Thread.currentThread().getName());
		}
		// 1000 lines of code
		;;;;;;;;;;
		;;;;;;;;;;
		;;;;;;;;;;
		
		
	}
	
	
}
class myThread8 extends Thread
{
	Display2 d;
	String name;
	myThread8(Display2 d,String name){
		this.d=d;
		this.name=name;
	}
	@Override
	public void run() {
		d.wish(name);
	}
	
}


public class BlockLevelSynchronized {

	public static void main(String[] args) {
		Display2 d=new Display2();
		myThread8 m=new myThread8(d, "mohit");
		myThread8 m2=new myThread8(d, "Virat");
		m.setName("Mohit_Thread ");
		m.start();
		m2.setName("Virat_Thread");
		
		m2.start();

	}

}

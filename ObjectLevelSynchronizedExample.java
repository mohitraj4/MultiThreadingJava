package multiThreading_Part_2;
class Display{
	public synchronized void wish(String name) {
		for(int i=1;i<=5;i++) {
			System.out.print("Your Dispaly is Working:");
			try {
				Thread.sleep(1000);
			}
			catch(InterruptedException ie) {
				
			}
			System.out.println(name);
// Using synchronized keyword only one thread can access at a time
//In MultiThreading All thread Can access at a same Time. Disadvantage of MultiThreading
		}
		
		
	}
}
class myTv extends Thread{
	Display d;
	String name;
	
	public  myTv(Display d, String name){
		this.d=d;
		this.name=name;
	}	
	
	@Override
	public void run() {
		d.wish(name);
	}	
}

public class ObjectLevelSynchronizedExample {
	public static void main(String[] args) {
		Display d=new Display();
		//Display d1=new Display();
		//myTv t=new myTv(d1, "Mohit");
		myTv t2=new myTv(d,"Kohli");
	//	t.start();
		t2.start();
		
		
	}

	

	
		

}

		
		

	



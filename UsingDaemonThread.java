package multiThreading_Part_2;
class Justthread extends Thread{
	@Override
	public void run() {
		if(Thread.currentThread().isDaemon()) {  // To check daemon thread is there or not
			System.out.println("Daemon Thread");
		}
		else {
			System.out.println("Child thread");
		}
		
		
	}
}

public class UsingDaemonThread {
	public static void main(String[] args) {
		System.out.println("Main thread"); 
		Justthread jt=new Justthread();
	//	jt.setDaemon(true); // For creating Daemon thread to declare setDaemon();
		jt.start();
		
		
	}

}

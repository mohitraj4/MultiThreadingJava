package multiThreading_Part_2;
class Threada extends Thread{
	int total=0;
	@Override
	public void run() {
		System.out.println("hehehhe"); // Step 2
		
		synchronized(this) {
			System.out.println("Child thread going to execution"); // Step 3
			for(int i=1;i<=100;i++) {
				int total=+i;
				
			}
			System.out.println("Child thread giving noyification call"); // Step 4
			this.notify();
			
		}
	}
}



public class Exmpl8 {
	public static void main(String[] args) throws InterruptedException  {
		Threada t=new Threada();
		t.start();
		
		// 2threads are here=> main thread, child thread
		
		synchronized(t) {
			System.out.println("Main thread calling wait() method"); // Step 1
			t.wait();
			System.out.println("Main thread got notification call"); // Step 5
			System.out.println(t.total);
				
			}
		
	}

}

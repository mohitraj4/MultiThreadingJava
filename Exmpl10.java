package multiThreading_Part_2;
class mythreade extends Thread{
	int total=0;
	@Override
	public void run() {
		
		synchronized(this) {
			System.out.println("Thread are going to execute");
			for(int i=1;i<=50;i++) {
				total=total+i;
			}
			this.notify();
		}
	}
	
}

public class Exmpl10 {

	public static void main(String[] args) throws InterruptedException {
		mythreade m=new mythreade();
		m.start();
		
		
		synchronized(m) {
			System.out.println("No of ACtive threads are"+Thread.activeCount());
			
			m.wait(20000);
			System.out.println("Active threads are "+Thread.activeCount());
			System.out.println(m.total);
			}

	}

}

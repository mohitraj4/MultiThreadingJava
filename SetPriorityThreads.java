package multiThreadingJava;
class Wcc extends Thread{
	@Override
	public void run() {
		System.out.println(Thread.currentThread().getPriority());
		for(int a=1;a<=5;a++) {
			System.out.println("Child "+a);
			
		}
	}
}

public class SetPriorityThreads {
	public static void main(String[] args) {
		Wcc w=new Wcc();	
		w.setPriority(10);
		w.start();
		
		Thread.currentThread().setPriority(5);
		System.out.println(Thread.currentThread().getPriority());
		
		

	}

}

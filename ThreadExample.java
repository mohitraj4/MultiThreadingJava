package multiThreadingJava;

class myNewThread extends Thread{
	@Override
	public void run() {
		
		Thread.currentThread().setName("MohitRajChildThread");
		System.out.println(Thread.currentThread().getName());
		
	}
}


public class ThreadExample {

	public static void main(String[] args) {
		Thread t=new Thread(new myNewThread()); //
		t.start();
		
		Thread.currentThread().setName("MohitMainThread");
		System.out.println(Thread.currentThread().getName());
		
		
		
		System.out.println(100/0);
		
		

	}

}

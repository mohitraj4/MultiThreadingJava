package multiThreadingJava;
class AtmCalc implements Runnable{
	@Override
	public void run() {
		Thread.currentThread().setName("ChildThread.Mohit");
		System.out.println(Thread.currentThread().getName());
		
		
	}
}
class BtmCalc implements Runnable{
	@Override
	public void run() {
		Thread.currentThread().setName("ChildThreadSecond.Mohit");
		System.out.println(Thread.currentThread().getName());
		
	}
}


public class ThreadExampleNew {
	public static void main(String[] args) {
		AtmCalc a=new AtmCalc();
		Thread t=new Thread(a);
		
		
		
		BtmCalc b=new BtmCalc();
		Thread t1=new Thread(b);
		t1.start();
		t.start();
		
		Thread.currentThread().setName("MainThread.Mohit");
		System.out.println(Thread.currentThread().getName());
		
		
		

	}

}

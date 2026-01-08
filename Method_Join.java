package multiThreadingJava;
class Man3 extends Thread{
	@Override
	public void run() {
		String name=Thread.currentThread().getName();
		for(int i=1;i<=4;i++)
		{
			System.out.println(name);
		}
	}
}

public class Method_Join {
	public static void main(String[] args) throws InterruptedException  {
		Man3 m=new Man3();
		Man3 m1=new Man3();
		Man3 m2=new Man3();
		m.setName("Thread 1");
		m1.setName("Thread 2");
		m2.setName("Thread 3");
		
		
		m2.start();
		
		m2.join();
		

			
		
		m.start();
		m1.start();

	}

}

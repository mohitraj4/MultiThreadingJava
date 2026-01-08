package multiThreadingJava;
class Man22 extends Thread{
	@Override
	public void run() {
		for(int i=1;i<=5;i++) {
			System.out.println("Child Thread."+i);	
			Thread.yield();
		}
	}
}
public class Method2_Yield {
	public static void main(String[] args) {
		Man22 m=new Man22();
		m.start();
		
		
		
		for(int i=1;i<=5;i++) {
			System.out.println("Main thread========="+i);
			
		}
	}

}

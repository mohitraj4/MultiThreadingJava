package multiThreadingJava;
class Man1 extends Thread{
	@Override
	public void run() {
		for(int i=1;i<=5;i++) {
			
			System.out.println("Child Thread"+i);
			Thread.yield();
		}
	}
}class Man2 extends Thread{
	@Override
	public void run() {
		for(int i=1;i<=5;i++) {
			
			System.out.println("Child Thread Second "+i);
		}
	}
}


public class MethodYield {
	public static void main(String[] args) {
		Man1 m=new Man1();
		Man2 mi=new Man2();
		
		m.start();
		
		mi.start();
		
	
		

	}

}

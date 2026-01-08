package multiThreadingJava;
class Mane extends Thread{
	@Override
	public void run() {
		for(double i=1;i<=5;i++) {
			System.out.println("Child thread");
			try {
			Thread.sleep(2000);
			}
			catch(Exception eu) {
				
			}
		}
	}
}

public class Method2_Join {

	public static void main(String[] args) throws InterruptedException {
		
		Mane m=new Mane();
		m.start();
		
		m.join(1000);
		
		
		
		for(int i=1;i<=5;i++) {
			System.out.println("Main thread========="+i);
			
		}
	}

}

		

	



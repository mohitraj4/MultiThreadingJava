package multiThreadingJava;
class Home extends Thread{
	
}
public class MohiExmple {
	public static void main(String[] args) {
		Home h=new Home() {
			@Override
			public void run() {
				for(int i=1;i<=5;i++) {
					System.out.println("Child Thread===");
				}
			}
		};
		h.start();
		
		
		
		
		
		
		for(int i=1;i<=5;i++) {
			System.out.println("Main Thread");
		}
		
		
		
		            
		           
	}

}

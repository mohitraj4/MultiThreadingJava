package multiThreading_Part_2;
class Execution extends Thread{
	@Override
	public void run() {
		while(true) {
			System.out.println("Auto saving data..");
			try {
				Thread.sleep(2000);
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}
	}
}

public class IsdeamonEx {

	public static void main(String[] args) {
		 Execution e=new  Execution();
		 e.setDaemon(true);
		 e.start();
		 
		 // Main Method work
		 
		 for(int i=1;i<=5;i++) {
			 System.out.println("Main task execution step: "+i);
			 try {
				 Thread.sleep(2000);
			 }
			 catch(Exception ef) {
				 ef.printStackTrace();
			 }
		 }
		 System.out.println("Main thread finished execution");

	}

}

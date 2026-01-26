package multiThreading_Part_2;
class totalEarning extends Thread{
	int total=0;
	@Override
	public void run() {
		
		synchronized(this) {          // Synchronized-Block
		for(int i=1;i<=10;i++) {
			total=total+100;
		}
		this.notify();
			
			
		}
	}
}

public class DeadlockExmpl {
    public static void main(String[] args) throws InterruptedException {
    	totalEarning tt=new totalEarning();
    	tt.start();
    	
    	synchronized(tt) {   // Synchronized-Block
    		tt.wait();
    		System.out.println("Total Earning: "+tt.total+ " Rs");
    	}
    	
    	
	
   }
}

package multiThreadingJava;

public class Method_Sleep {

	public static void main(String[] args) throws InterruptedException {
		for(int i=1;i<=8;i++) {
			System.out.println("Line "+i);
			Thread.sleep(1000);
		}

	}

}

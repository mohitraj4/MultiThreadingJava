package multiThreadingJava;
class Mythreadss extends Thread{
	public void run() {
		System.out.println("NO ARGUMENTS METHOD");
	}
	
	public void start() {
		//super.start();//if this called then run()method will be executed.
		System.out.println("Start arg method");
	}
}

public class OverrideStartMethod {
	public static void main(String[] args) {
		Mythreadss m=new Mythreadss();
		m.start();
		System.out.println("Main threads");

	}

}

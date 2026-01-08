package multiThreadingJava;
class MainE extends Thread{
	@Override
	public void run() {
		for(int j=1;j<=3;j++) {
		System.out.println("Zero-arguments method"+j);
		}
	}
	
	public void run(int i) {  // It is not called by start()method becoz its a run()method with arguments.
		System.out.println("Method with arguments======");
	}
}

public class WorkThreadExample {
	public static void main(String[] args) {
		MainE m=new MainE();
		m.start(); //Internally call zero argument run() method in Multi-Threading
		m.run(2); //Explicitly making a call and executed by main thread
		for(int i=1;i<=3;i++) {
		System.out.println("Main thread"+i);
		}
	}

}

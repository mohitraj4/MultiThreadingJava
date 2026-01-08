package multiThreadingJava;
class Calculate implements Runnable
{
	@Override
	public void run() {
		for(int s=1;s<=5;s++) {
			System.out.println("Runnable interface"+s);
		}
	}
}
class Calculate1 implements Runnable
{
	@Override
	public void run() {
		for(int k=1;k<=5;k++) {
			System.out.println("Child Runnable interface"+k);
		}
	}
}

public class RunnableInterfaceEx2 {

	public static void main(String[] args) {
		Thread t=new Thread(new Calculate());
		Thread t1=new Thread(new Calculate1());
		t.start();
		t1.start();
		
		for(int b=1;b<=5;b++) {
			System.out.println("Main Thread====="+b);
		}
	}

}

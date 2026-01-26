package multiThreading_Part_2;
class Display1{
	public static synchronized void displayNumber() {
		for(int i=1;i<=10;i++) {
			System.out.print(i);  // Using static keyword for Class Level Synchronized Method
			try {
				Thread.sleep(2000);
			}
			catch(InterruptedException e) {
				
			}
		}
	}
	public static synchronized void displayCharacter() {
		for(int j=65;j<=75;j++) {
			System.out.print((char)j);
			try {
			Thread.sleep(2000);
			}
			catch(InterruptedException e1) {
				
			}
		}
	}
}
class myThread1 extends Thread{
	Display1 d;
	myThread1(Display1 d){  //Constructor of myThread1
		this.d=d;
	}
	@Override
	public void run() {
		d.displayNumber();
	}
	
}

class myThread2 extends Thread{
	Display1 d;
	myThread2(Display1 d){  //Constructor of myThread2
		this.d=d;
	}
	@Override
	public void run() {
		d.displayCharacter();
	}
	
}


public class ClassLevelSynchronizedExampl {

	public static void main(String[] args) {
		Display1 d1=new Display1();
		myThread1 t1=new myThread1(d1);
		myThread2 t2=new myThread2(d1);
		t1.start();
		t2.start();
	}




	}



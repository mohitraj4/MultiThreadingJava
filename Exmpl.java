package multiThreading_Part_2;
class Bank extends Thread
{
	int Bankbalance=10000;
	int withdrawl;
	
	Bank(int withdrawl)
	{
		this.withdrawl=withdrawl;
	}
	@Override
	public synchronized void run() {
		String name=Thread.currentThread().getName();
		if(Bankbalance>=withdrawl)
		{
			System.out.println(name +" Withdrawn Money");
			Bankbalance-=withdrawl;
		}
		else
		{
			System.out.println("Insufficient Balance");
		}
	}
}

public class Exmpl {

	public static void main(String[] args) {
		Bank b=new Bank(6000);
		
		Thread t1=new Thread(b);
		Thread t2=new Thread(b);
		t1.setName("Ram");
		t2.setName("Raj");
		
		
		
		t1.start();
		t2.start();
		
		
	}

}

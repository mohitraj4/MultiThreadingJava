package multiThreading_Part_2;
class BookTheatreSeatt{
	 static int totalseats=10;
	
	  static synchronized  void bookseat(int seats) {	
		
		if(totalseats>=seats) 
		{
			System.out.println(seats +" Seat booked Sucessfully");
			totalseats=totalseats-seats;
			System.out.println(totalseats + " seats are Lefted.");
		}
		else
		{
			System.out.println("Seats are Not Available only" +totalseats+"seats Lefted");
			
		}
		
		
	
    }
}


class myThreading1 extends Thread{
	BookTheatreSeatt b;
	int seats;	
	myThreading1(BookTheatreSeatt b,int seats){
		this.b=b ;
		this.seats=seats;
	}
	@Override
	public void run() {
		b.bookseat(seats);
	}
	
}


class myThreading2 extends Thread{
	BookTheatreSeatt b;
	int seats;
	myThreading2(BookTheatreSeatt b, int seats){
		this.b=b;
		this.seats=seats;
		}
	@Override
	public void run() {
		b.bookseat(seats);
	}
	
	
}

public class Empl9 {

	public static void main(String[] args) {
		
		BookTheatreSeatt bt=new BookTheatreSeatt();
		myThreading1 mt1=new myThreading1(bt,4);
		mt1.start();
		
		myThreading2 mt2=new myThreading2(bt,6);
		mt2.start();
		System.out.println("============================================");	
		BookTheatreSeatt bt22=new BookTheatreSeatt();
		myThreading1 mt3=new myThreading1(bt22,3);
		mt3.start();
		
		myThreading2 mt4=new myThreading2(bt22,6);
		mt4.start();
		
	}
}



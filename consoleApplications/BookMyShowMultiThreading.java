package consoleApplications;

import java.util.Scanner;

class MovieBooking{
	int AvailableSeats=10;
	synchronized void BookingTickets(String name,int seats) {
		System.out.println(name+" user trying to book tickets:"+seats+"tickets");
		if(AvailableSeats>=seats) {
			System.out.println("Booking Tickets for user:"+name);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			AvailableSeats=AvailableSeats-seats;
			System.out.println(name+" Tickets Booked Successfully:"+seats);
			System.out.println("Remaining Available Seat:"+AvailableSeats);
		}else {
			System.out.println(name+" Sorry No seats Available:"+seats);
			System.out.println("Try for next Show..");	
		}
	}
}
class users extends Thread{
	MovieBooking booking;
	String UserName;
	int seats;
	public users(MovieBooking booking, String userName, int seats) {
		super();
		this.booking = booking;
		UserName = userName;
		this.seats = seats;
	}
	@Override
	public void run() {
		 booking.BookingTickets(UserName, seats);
	}	
}
public class BookMyShowMultiThreading {
	public static void main(String[] args) {
	    System.out.println("Welcome to BookMyShow...");
	    Scanner sc = new Scanner(System.in);
	    MovieBooking m1 = new MovieBooking();
	    System.out.print("Enter number of users: ");
	    int n = sc.nextInt();
	    users[] u = new users[n];
	    for (int i = 0; i < n; i++) {
	        System.out.print("Enter user name: ");
	        String name = sc.next();
	        System.out.print("Enter number of tickets: ");
	        int seats = sc.nextInt();
	        u[i] = new users(m1, name, seats);
	    }
	    for (int i = 0; i < n; i++) {
	        u[i].start();
	    }
	    sc.close();
	}
}
package JavaConsoleProjects;

import java.util.*;
import java.util.Scanner;


class Movie {
    final String title;
    
    public Movie(String title) {
        this.title = title;
    }
    public String getTitle() {
        return title;
    }
}


class Seat {
    final int seatNum;
    final int row;
    final int col;
    boolean isAvailable;
    
    public Seat(int seatNum, int row, int col) {
        this.seatNum = seatNum;
        this.row = row;
        this.col = col;
        this.isAvailable  = true;
    }
    public int getSeatNumber() {
        return seatNum;
    }
    public int getRow() {
        return row;
    }
    public int getCol() {
        return col;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    public void book() {
        isAvailable = false;
    }
    
}

class SeatsSelection {
    final List<Seat> seats;
    
    public SeatsSelection(List<Seat> seats) {
        this.seats = seats;
    } 
    
    public void displaySeats() {
        System.out.println("\nAvailable seats");
        for(Seat seat : seats) {
            if(seat.isAvailable()) {
                System.out.println("Seat Number: " + seat.getSeatNumber() + " Row: " + seat.getRow() + " Column: " + seat.getCol());
            }
        }
    }
    public boolean bookSeat(int seatNum) {
        for(Seat seat : seats) {
            if(seat.getSeatNumber() == seatNum && seat.isAvailable() ) {
                seat.book();
                System.out.println("Seat Booked Successfully");
                return true;
            }
        }
        System.out.println("Seat is not Available  or invalid seat number");
        return false; 
    }
    
}


class Booking {
    final Movie movie;
    final Seat seat;
    final long timestamp;
    public Booking(Movie movie, Seat seat) {
        this.movie = movie;
        this.seat = seat;
        this.timestamp = System.currentTimeMillis();
    }
    public Movie getMovie() {
        return movie;
    }

    public Seat getSeat() {
        return seat;
    }

    public long getTimestamp() {
        return timestamp;
    }
}



public class movie
{
	public static void main(String[] args) {
	    Scanner scanner = new Scanner(System.in);
	    
	    // Available Movies
	    List<Movie> movies = new ArrayList<>();
	    movies.add(new Movie("Leo"));
	    movies.add(new Movie("Deadpool"));
	    movies.add(new Movie("GoatLife"));
	    
	    System.out.println("\nAvailable Movies: ");
	    for(int i=0; i < movies.size(); i++) {
	        System.out.println((i+1) + ". " + movies.get(i).getTitle());
	    }
	    //Getting movie title
	    System.out.println("\nEnter the movie number you want to watch: ");
	    int selectedMovie = scanner.nextInt();
	    @SuppressWarnings("unused")
        Movie movieIndex = movies.get(selectedMovie - 1);
	    
	    //Available Seats
	    List<Seat> seats = new ArrayList<>();
	    // creating seats and adding to list
	    System.out.println("\nRow 1 starts from Screen");
	    seats.add(new Seat(1, 1, 1));
	    seats.add(new Seat(2, 1, 2));
	    seats.add(new Seat(3, 2, 2));
	    seats.add(new Seat(4, 2, 3));
	    seats.add(new Seat(5, 3, 3));
	    
	    //Displaying the seats
	    SeatsSelection seatsSelection = new SeatsSelection(seats);
	    seatsSelection.displaySeats();

        //Book the seat
        System.out.println("Enter the seat number you want to book: ");
        int selectedSeatNum = scanner.nextInt();
	    
	    //Booking selected seat
        seatsSelection.bookSeat(selectedSeatNum);
	    
	    
	    scanner.close();
	}
}

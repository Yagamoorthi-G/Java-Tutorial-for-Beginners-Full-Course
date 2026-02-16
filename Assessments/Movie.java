package DA;

class MovieTicket { 
    String ticketId; 
    String movieName; 
    double price; 
    MovieTicket() { 
        ticketId = "T101"; 
        movieName = "Default"; 
        price = 150.0; 
    } 
 
    MovieTicket(String ticketId) { 
        this.ticketId = ticketId; 
        this.movieName = "Default"; 
        this.price = 150.0; 
    } 
    MovieTicket(String ticketId, String movieName) { 
        this.ticketId=ticketId; 
        this.movieName=movieName; 
        this.price = 150.0; 
    } 
 
    MovieTicket(String ticketId, String movieName, double price) { 
        this.ticketId=ticketId; 
        this.movieName=movieName; 
        this.price=price; 
    } 
 
    void displayTicket() { 
        System.out.println("\nTicket ID: " + ticketId);
        System.out.println("Movie Name: " + movieName);
        System.out.println("Price " + String.format("%.2f", price));
    } 
} 

public class Movie {
    public static void main(String[] args) { 
        MovieTicket tic1=new MovieTicket();  
        MovieTicket tic2=new MovieTicket("T102"); 
        MovieTicket tic3=new MovieTicket("T103", "Thunderbolts", 240); 
 
        tic1.displayTicket(); 
        tic2.displayTicket(); 
        tic3.displayTicket(); 
    }
}

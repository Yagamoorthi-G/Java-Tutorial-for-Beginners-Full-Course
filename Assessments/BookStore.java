package DA;

class Book { 
    String title; 
    String author; 
    double price; 
    Book(String title, String author, double price) { 
        this.title = title; 
        this.author = author; 
        this.price = price; 
    } 
    void applyDiscount(double percent) { 
        price-=(price*percent/100); 
        System.out.println("\nDicount Percent: " + percent);
        System.out.println("Book Name: " + title);
        System.out.println("New Price: " + String.format("%.2f", price));
    } 
    void applyDiscount(Book otherBook) { 
        System.out.println("\nComparing prices between \"" + title + "\" and \"" + otherBook.title + "\""); 
        if (this.price < otherBook.price) { 
            System.out.printf("\"%s\" is cheaper: %.2f INR\n", title, price); 
        } else if (this.price > otherBook.price) { 
            System.out.printf("\"%s\" is cheaper: %.2f INR\n", otherBook.title, otherBook.price); 
        } else { 
            System.out.println("Both books have the same price: " + price + " INR"); 
        } 
    } 
    void displayBook() { 
        System.out.println("Title: " + title);
        System.out.println("Author Name: " + author);
        System.out.println("Price: " + String.format("%.2f", price) + "\n");
    } 
}
public class BookStore {
    public static void main(String[] args) { 
        Book[] books = new Book[3]; 
        books[0] = new Book("Java", "Gosling", 999); 
        books[1] = new Book("DBMS", "Smith", 899); 
        books[2] = new Book("DSA", "Striver", 799); 
 
        System.out.println("Book Details Before Discount"); 
        for (Book b : books) { 
            b.displayBook(); 
        } 
 
        books[0].applyDiscount(15);  
        books[0].applyDiscount(books[1]); 
 
        System.out.println("\nBook Details After Discount"); 
        for (Book b : books) { 
            b.displayBook(); 
        } 
    }
}

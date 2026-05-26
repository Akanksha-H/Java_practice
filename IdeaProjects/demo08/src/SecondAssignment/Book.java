package SecondAssignment;

import java.util.InputMismatchException;

public class Book {

    public int bookId;
    public String title;
    public double price;

    Book(int bookId, String title, double price) {
        this.bookId = bookId;
        this.title = title;
        this.price = price;
    }

    static void main(String[] args) {
        Book[] books = new Book[5];
        books[0] = new Book(45115, "Java", 2100.22);
        books[1] = new Book(45114, "C#", 210.00);
        books[2] = new Book(45113, "Structured Query Language", 1500.00);
        books[3] = new Book(45112, "Database Management Systems", 100.00);
        books[4] = new Book(45111, "Python", 699.99);

        //TO CHECK NullPointerException
        //  books[4] = new Book(45111, null, 699.99);

        try {
            for (int i = 0; i < books.length; i++) {
                if (books[i].price > 700) {
                    System.out.println("This book price is larger than 700 " + books[i].title.toUpperCase());
                }
            }
        } catch (NullPointerException e) {
            System.out.println("Error: The value variable is null.");
        } catch (InputMismatchException e) {
            System.err.println("Error with input data: " + e.getMessage());
        }catch (Exception e) {
            System.out.println("Error: An unexpected error occurred.");
        } finally {
            System.out.println("Processing completed.");
        }

    }
}

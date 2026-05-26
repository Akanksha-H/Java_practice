package SeventhHandsOn;

public class LibraryBook {
    private String bookId;
    private String bookName;

    public String getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Account object distroyed");
    }

    public static void main(String[] args) {
        {
            LibraryBook libraryBook = new LibraryBook();

            libraryBook.setBookId("12545");
            libraryBook.setBookName("Java");

            System.out.println("Book ID = " + libraryBook.getBookId());
            System.out.println("Book name = " + libraryBook.getBookName());
        }
        System.gc();
    }
}

package lessons;

public class Library {

    String name;
    int years;
    Book[] books;

    Library(String name, int years, Book[] books){
        this.name = name;
        this.years = years;
        this.books = books;
    }
    void displayInfo(){
        System.out.println("this " + this.years + " " + this.name);
        System.out.println("lessons.Book available: ");
        for(Book book : books){
            System.out.println(book.displayInfo());
        }
    }
}

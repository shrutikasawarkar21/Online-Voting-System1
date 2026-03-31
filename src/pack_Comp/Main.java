package pack_Comp;

public class Main {
    public static void main(String[] args) {
        Book book = new Book();
        book.setBookname("Hello World");
        book.setBookpages(800);
        book.setBookprice(567.70f);

        Author author = new Author();
        author.setAuthorage(45);
        author.setAuthorcountry("India");
        author.setAuthorname("Ram");
        author.setBook(book);

        System.out.println("Author name" + author.getAuthorname());
        System.out.println("Country name" + author.getAuthorcountry());
        System.out.println("age is" + author.getAuthorage());

        System.out.println("book name is" + author.getBook().getBookname());
        System.out.println("book pages is" + author.getBook().getBookpages());
        System.out.println("book price is" + author.getBook().getBookprice());
    }
}





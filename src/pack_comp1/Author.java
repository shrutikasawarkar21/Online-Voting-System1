package pack_comp1;


import pack_Composition.Book;

public class Author {
    private int authorage;
    private String authorname,authorcountry;
    private Book [] books;
    public Author(){
        books=new Book[3];
    }

    public int getAuthorage() {
        return authorage;
    }

    public String getAuthorcountry() {
        return authorcountry;
    }

    public String getAuthorname() {
        return authorname;
    }

    public void setAuthorage(int authorage) {
        this.authorage = authorage;
    }

    public void setAuthorcountry(String authorcountry) {
        this.authorcountry = authorcountry;
    }

    public void setAuthorname(String authorname) {
        this.authorname = authorname;
    }

    public Book[] getBooks() {
        return books;
    }

    public void setBooks(Book[] books) {
        this.books = books;
    }
}

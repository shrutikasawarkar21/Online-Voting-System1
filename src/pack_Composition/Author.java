package pack_Composition;

public class Author {
    private int authorage;
    private String authorname,authorcountry;
    private Book book[];

    public Author(int size)
    {
        book=new Book[size];
    }

    public int getAuthorage() {
        return authorage;
    }

    public String getAuthorname() {
        return authorname;
    }

    public String getAuthorcountry() {
        return authorcountry;
    }

    public void setAuthorage(int authorage) {
        this.authorage = authorage;
    }

    public void setAuthorname(String authorname) {
        this.authorname = authorname;
    }

    public void setAuthorcountry(String authorcountry) {
        this.authorcountry = authorcountry;
    }

    public Book[] getBook() {
        return book;
    }

    public void setBook(Book book[]) {
        this.book = book;
    }


}

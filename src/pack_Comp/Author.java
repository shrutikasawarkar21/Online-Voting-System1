package pack_Comp;

public class Author {
    private int authorage;
    private String authorname,authorcountry;
    private Book book;
    public Author()
    {
        book=new Book();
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

    public void setBook(Book book) {
        this.book = book;
    }

    public Book getBook() {
        return book;
    }
}

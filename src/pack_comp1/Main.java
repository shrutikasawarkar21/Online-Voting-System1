package pack_comp1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Author[]author=new Author[3];
        for (int i = 0; i < 3; i++) {
            author[i] = new Author();
            System.out.println("Enter the author name");
            String a = sc.next();
            System.out.println("Enter the country name");
            String c = sc.next();
            System.out.println("Enter the author age");
            int ag = sc.nextInt();

            Book[] book = new Book[3];
            for (int j = 0; j < book.length; j++) {
                book[j] = new Book();
                System.out.println("Enter the book name");
                String n = sc.next();
                System.out.println("Enter the book price");
                float p = sc.nextFloat();
                System.out.println("Enter the book pages");
                int pg = sc.nextInt();

                book[j].setBookpages(pg);
                book[j].setBookname(n);
                book[j].setBookprice(p);
            }
           // author[i].setBooks(Book);
            author[i].setAuthorage(ag);
            author[i].setAuthorname(a);
            author[i].setAuthorcountry(c);
        }
        for(int i=0;i<3;i++) {
            System.out.println("age is" + author[i].getAuthorage());
            System.out.println("author name is:" + author[i].getAuthorname());
            System.out.println("Country is:" + author[i].getAuthorcountry());

            for (int j = 0; j < 3; j++) {
                System.out.println("book name is" + author[i].getBooks()[j].getBookname());
                System.out.println("book pages is:" + author[i].getBooks()[j].getBookpages());
                System.out.println("book price is:" + author[i].getBooks()[j].getBookprice());
                System.out.println();
            }
            System.out.println();
            System.out.println();
        }


            }


            }





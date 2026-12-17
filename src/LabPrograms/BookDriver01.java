package LabPrograms;

import java.awt.print.Book;

class book{
    int BookId;
    String bookname;
    String author;
    double price;

    book(){
        BookId = 101;
        bookname =  "Unknown";
        author =  "Not assigned";
        price =  0.0;
    }
    book(int BookId, String bookname,String author, double price){
        this.BookId = BookId;
        this.bookname = bookname;
        this.author = author;
        this.price = price;

    }
    book(int BookId, String bookname){
        this.BookId = BookId;
        this.bookname = bookname;
        this.author = "Not assigned";
        this.price=0.0;
    }
    book(int BookId, String bookname,String author){
        this.BookId = BookId;
        this.bookname = bookname;
        this.author = author;
        this.price = 0.0;
    }
    void Display(){
        System.out.println("Book Id  :" + BookId);
        System.out.println("Book Name  :" + bookname);
        System.out.println("Author os the book  :" + author);
        System.out.println("Price of the book  :" + price);
        System.out.println("..................................");
    }
}
public class BookDriver01 {
    public static void main(String[] args) {
        book b1 = new book();

        book b2 = new book(102, "Java Programming", "James s", 450.50);

        book b3 = new book(203, "Python Programming");

        book b4 = new book(104, "Effective Java", "Josh H");

        b1.Display();
        b2.Display();
        b3.Display();
        b4.Display();

    }
}
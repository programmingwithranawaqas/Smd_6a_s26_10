package com.example.smd_6a_s26_10;

public class Book {
    private int bookId;
    private String bookName;
    private String bookAuthor;
    private String publicationDate;


    public Book()
    {

    }

    public Book(int bookId, String bookName, String bookAuthor, String publicationDate) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.bookAuthor = bookAuthor;
        this.publicationDate = publicationDate;
    }

    public Book(String bookName, String bookAuthor, String publicationDate) {
        this.bookName = bookName;
        this.bookAuthor = bookAuthor;
        this.publicationDate = publicationDate;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getBookAuthor() {
        return bookAuthor;
    }

    public void setBookAuthor(String bookAuthor) {
        this.bookAuthor = bookAuthor;
    }

    public String getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(String publicationDate) {
        this.publicationDate = publicationDate;
    }


}

package com.lms.entity;

public class Book {
    private Integer id;
    private String title;
    private String author;
    private Double price;
    private String isbn;
    private Boolean isBorrowed;
    private Integer borrowerId;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public Boolean getBorrowed() { return isBorrowed; }
    public void setBorrowed(Boolean borrowed) { isBorrowed = borrowed; }
    public Integer getBorrowerId() { return borrowerId; }
    public void setBorrowerId(Integer borrowerId) { this.borrowerId = borrowerId; }
}

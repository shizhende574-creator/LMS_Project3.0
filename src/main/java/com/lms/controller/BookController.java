package com.lms.controller;

import com.lms.entity.Book;
import com.lms.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {
    @Autowired
    private BookService bookService;

    @GetMapping("/books")
    public List<Book> getBooks() {
        return bookService.getAllBooks();
    }

    @PostMapping("/books")
    public String addBook(@RequestBody Book book) {
        bookService.addBook(book);
        return "✅ 新增图书成功！";
    }

    @PutMapping("/books/{isbn}/borrow")
    public String borrow(@PathVariable String isbn, @RequestParam Integer userId) {
        return bookService.borrowBook(isbn, userId);
    }

    @PutMapping("/books/{isbn}/return")
    public String returnBook(@PathVariable String isbn) {
        return bookService.returnBook(isbn);
    }

    @GetMapping("/books/search")
    public List<Book> search(@RequestParam String q) {
        // 如果搜索词为空，就返回所有书
        if (q == null || q.trim().isEmpty()) {
            return bookService.getAllBooks();
        }
        return bookService.searchBooks(q);
    }
}
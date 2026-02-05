package com.lms.service;

import com.lms.entity.Book;
import com.lms.mapper.BookMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookMapper bookMapper;

    public List<Book> getAllBooks() {
        return bookMapper.findAll();
    }

    public void addBook(Book book) {
        bookMapper.save(book);
    }

    //借书
    public String borrowBook(String isbn, Integer userId) {
        Book book = bookMapper.findByIsbn(isbn);

        if (book == null) {
            return "❌ 借阅失败：找不到 ISBN 为 " + isbn + " 的书！";
        }
        if (book.getBorrowed()) {
            return "❌ 借阅失败：《" + book.getTitle() + "》 已经被借走了！";
        }

        bookMapper.borrow(isbn, userId);

        return "✅ 成功借阅：《" + book.getTitle() + "》";
    }

    //还书
    public String returnBook(String isbn) {
        Book book = bookMapper.findByIsbn(isbn);

        if (book == null) {
            return "❌ 归还失败：找不到这本书！";
        }
        if (!book.getBorrowed()) {
            return "❌ 归还失败：《" + book.getTitle() + "》 已经在架上了，不需要归还。";
        }

        bookMapper.returnBook(isbn);

        return "✅ 成功归还：《" + book.getTitle() + "》";
    }

    //搜索
    public List<Book> searchBooks(String keyword) {
        return bookMapper.search(keyword);
    }
}
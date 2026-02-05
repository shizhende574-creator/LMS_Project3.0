package com.lms.mapper;

import com.lms.entity.Book;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update; // 👈 记得导入这个！
import java.util.List;

@Mapper
public interface BookMapper {
    @Select("SELECT * FROM books")
    List<Book> findAll();

    //加书
    @Insert("INSERT INTO books (title, author, price, isbn, is_borrowed) " +
            "VALUES (#{title}, #{author}, #{price}, #{isbn}, #{isBorrowed})")
    void save(Book book);

    //查书
    @Select("SELECT * FROM books WHERE isbn = #{isbn}")
    Book findByIsbn(String isbn);

    //借阅条件
    // 修改原来的 updateStatus 方法，或者新增一个借书方法
    @Update("UPDATE books SET is_borrowed = true, borrower_id = #{userId} WHERE isbn = #{isbn}")
    void borrow(String isbn, Integer userId);
    @Update("UPDATE books SET is_borrowed = false, borrower_id = NULL WHERE isbn = #{isbn}")
    void returnBook(String isbn);

    // 模糊查询：根据 keyword 查书名或作者
    @Select("SELECT * FROM books WHERE title LIKE CONCAT('%',#{keyword},'%') OR author LIKE CONCAT('%',#{keyword},'%')")
    List<Book> search(String keyword);
}
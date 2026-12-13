package com.commonservice.librarysystem.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.commonservice.librarysystem.model.Book;

@Mapper
public interface Bookmapper {
    
    List<Book> getAllBooks();
}

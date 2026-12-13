package com.commonservice.librarysystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.commonservice.librarysystem.model.Book;
import com.commonservice.librarysystem.repository.Bookmapper;

@Service
public class BookService {

    private final Bookmapper bookMapper;

    BookService(Bookmapper bookMapper){
        this.bookMapper=bookMapper;
    }
    
    public List<Book> getAllBooks(){
        return bookMapper.getAllBooks();
    }
}

package com.commonservice.librarysystem.controller;

import static com.commonservice.librarysystem.util.AppConstants.ALLBOOKS;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.commonservice.librarysystem.model.Book;
import com.commonservice.librarysystem.service.BookService;

@RestController
public class BookController {
    
    private final BookService bookService;

    BookController(BookService bookService){
        this.bookService = bookService;
    }
    
    @GetMapping(ALLBOOKS)
    public List<Book> getAllBooks(){
        return bookService.getAllBooks();
    }
}

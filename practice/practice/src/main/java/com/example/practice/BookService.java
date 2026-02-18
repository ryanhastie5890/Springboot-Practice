package com.example.practice;

import org.springframework.stereotype.Service;

import java.time.Year;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    public Book createBook(String title, String author, int year){

        //validation
        if(title.isEmpty())
             throw new IllegalArgumentException("Book must have a title");

        if(year > Year.now().getValue())
            throw new IllegalArgumentException("Year must be current year or older");



        Book book = new Book()
                .setTitle(title)
                .setAuthor(author)
                .setYearNum(year);

        return bookRepository.save(book);
    }

    public Book getBook(Long id){
        return bookRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Book not found"));
    }
}
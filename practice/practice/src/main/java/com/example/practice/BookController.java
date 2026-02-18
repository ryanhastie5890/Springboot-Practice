package com.example.practice;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService){
        this.bookService = bookService;
    }

    @PostMapping
    public Book createBook(@RequestBody CreateBookRequest request){
        return bookService.createBook(request.title(), request.author(), request.year());
    }

    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id){
        return bookService.getBook(id);
    }

    @GetMapping("/")
    public String home(){
        return "Book API is running";
    }
}

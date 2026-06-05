package com.example.library.controller;

import com.example.library.entity.Book;
import com.example.library.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RestControllerAdvice
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book)
    {
        Book savedBook = bookService.createBook(book);
        return new ResponseEntity<>(savedBook, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks()
    {
        List<Book> allBooks = bookService.getAllBooks();
        return new ResponseEntity<>(allBooks,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id)
    {
        Book book= bookService.getBookById(id);
        return new ResponseEntity<>(book,HttpStatus.OK);
    }

    @PutMapping
    public ResponseEntity<Book> updateBook(@RequestBody Book book)
    {
        Book updated= bookService.updateBook(book.getId(),book);
        return new ResponseEntity<>(updated,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable long id)
    {
        bookService.deleteBook(id);
        return ResponseEntity.ok("Book deleted Successfully");
    }

    @GetMapping("/search/title")
    public ResponseEntity<List<Book>> searchBooksByTitle(@RequestParam("keyword") String keyword)
    {
        List<Book> found=bookService.searchByTitle(keyword);
        return ResponseEntity.ok(found);
    }

    @GetMapping("/search/author")
    public ResponseEntity<List<Book>> searchBookByAuthor(@RequestParam("keyword") String keyword)
    {
        List<Book> found=bookService.searchByAuthor(keyword);
        return ResponseEntity.ok(found);
    }
}

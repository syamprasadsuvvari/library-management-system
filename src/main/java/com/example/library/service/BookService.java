package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book createBook(Book book)
    {
        Book b= new Book();
        b.setTitle(book.getTitle());
        b.setAuthor(book.getAuthor());
        b.setIsbn(book.getIsbn());
        b.setQuantity(book.getQuantity());
        b.setAvailableCopies(book.getQuantity());

        return bookRepository.save(b);
    }

    public List<Book> getAllBooks()
    {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id)
    {
        return bookRepository.findById(id).orElseThrow(()->new NoSuchElementException("Book with that Id does not exist"));
    }

    public Book updateBook(Long id,Book bookDetails)
    {
        Book existingBook=bookRepository.findById(id).orElseThrow(()->new NoSuchElementException("Book with that Id doesn't exits"));

        existingBook.setTitle(bookDetails.getTitle());
        existingBook.setAuthor(bookDetails.getAuthor());
        existingBook.setIsbn(bookDetails.getIsbn());
        existingBook.setQuantity(bookDetails.getQuantity());
        existingBook.setAvailableCopies(bookDetails.getAvailableCopies());

        return bookRepository.save(existingBook);
    }

    public void deleteBook(Long id)
    {
        bookRepository.deleteById(id);
    }

    public List<Book> searchByTitle(String title)
    {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Book> searchByAuthor(String author)
    {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }

}

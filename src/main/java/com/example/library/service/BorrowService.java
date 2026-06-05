package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.entity.BorrowRecord;
import com.example.library.repository.BookRepository;
import com.example.library.repository.BorrowRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BorrowService {

    public final BorrowRepository borrowRepository;
    public final BookService bookService;
    private final BookRepository bookRepository;

    public BorrowService(BorrowRepository borrowRepository, BookService bookService, BookRepository bookRepository) {
        this.borrowRepository = borrowRepository;
        this.bookService = bookService;
        this.bookRepository = bookRepository;
    }

    public BorrowRecord borrowBook(Long bookId, String studentName, String studentId)
    {
        Book borrowedBook= bookService.getBookById(bookId);

        if(borrowedBook.getAvailableCopies()<=0)
        {
            throw new IllegalStateException("Book is out of stock");
        }

        BorrowRecord borrowRecord = new BorrowRecord();

        borrowRecord.setStudentName(studentName);
        borrowRecord.setStudentId(studentId);
        borrowRecord.setBorrowDate(LocalDate.now());
        borrowRecord.setReturned(false);
        borrowRecord.setBook(borrowedBook);

        borrowedBook.setAvailableCopies(borrowedBook.getAvailableCopies()-1);
        
        return borrowRepository.save(borrowRecord);
    }

    public BorrowRecord returnBook(Long borrowId)
    {
        BorrowRecord record=borrowRepository.findById(borrowId).orElseThrow(()->new EntityNotFoundException("Record Not Found"));

        if(record.isReturned()) throw new IllegalStateException("Book is already Returned");

        record.setReturned(true);
        record.setReturnDate(LocalDate.now());

        Book book=record.getBook();
        book.setAvailableCopies(book.getAvailableCopies()+1);

        bookRepository.save(book);
        return record;
    }

    public List<BorrowRecord> getAllBorrowRecords()
    {
        return borrowRepository.findAll();
    }
}

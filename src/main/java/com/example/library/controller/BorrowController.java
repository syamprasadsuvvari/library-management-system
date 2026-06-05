package com.example.library.controller;

import com.example.library.entity.BorrowRecord;
import com.example.library.service.BorrowService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RestControllerAdvice
@RequestMapping("/borrow")
public class BorrowController {
    private final BorrowService borrowService;

    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    @PostMapping("/{id}")
    public ResponseEntity<BorrowRecord> createBorrow(@PathVariable long id,@RequestParam String studentName,@RequestParam String studentId)
    {
        BorrowRecord borrow= borrowService.borrowBook(id,studentName,studentId);
        return new ResponseEntity<>(borrow, HttpStatus.CREATED);
    }

    @PutMapping("/return/{id}")
    public ResponseEntity<BorrowRecord> returnBorrow(@PathVariable long id)
    {
        BorrowRecord ret=borrowService.returnBook(id);
        return new ResponseEntity<>(ret,HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<List<BorrowRecord>> allBorrowRecords()
    {
        List<BorrowRecord> all=borrowService.getAllBorrowRecords();
        return new ResponseEntity<>(all,HttpStatus.OK);
    }
}

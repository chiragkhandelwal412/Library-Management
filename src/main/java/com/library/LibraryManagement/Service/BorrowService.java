package com.library.LibraryManagement.Service;

import com.library.LibraryManagement.Entity.Book;
import com.library.LibraryManagement.Entity.BorrowRecord;
import com.library.LibraryManagement.Entity.User;
import com.library.LibraryManagement.Repository.BookRepository;
import com.library.LibraryManagement.Repository.BorrowRecordRepository;
import com.library.LibraryManagement.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class BorrowService {

    private final BorrowRecordRepository borrowRecordRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public BorrowService(BorrowRecordRepository borrowRecordRepository, BookRepository bookRepository, UserRepository userRepository) {
        this.borrowRecordRepository = borrowRecordRepository;
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
    }

    public String borrowBook(Long userId, Long bookId) {
        User user = userRepository.findById(userId).orElseThrow();
        Book book = bookRepository.findById(bookId).orElseThrow();

        if (book.getAvailableCopies() <= 0) {
            return "Book not available!";
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        BorrowRecord record = new BorrowRecord();
        record.setUser(user);
        record.setBook(book);
        record.setIssueDate(LocalDate.now());
        record.setFine(0.0);
        borrowRecordRepository.save(record);

        return "Book borrowed successfully!";
    }

    public String returnBook(Long borrowId) {
        BorrowRecord record = borrowRecordRepository.findById(borrowId).orElseThrow();
        Book book = record.getBook();

        record.setReturnDate(LocalDate.now());

        long daysBetween = ChronoUnit.DAYS.between(record.getIssueDate(), record.getReturnDate());
        if (daysBetween > 7) { // 7 din ka limit
            double fine = (daysBetween - 7) * 5; // ₹5 per extra din
            record.setFine(fine);
        }

        borrowRecordRepository.save(record);

        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        return "Book returned successfully! Fine: ₹" + record.getFine();
    }

    public List<BorrowRecord> getAllRecords() {
        return borrowRecordRepository.findAll();
    }
}

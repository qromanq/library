package com.library.service;

import com.library.entity.Book;
import com.library.entity.Loan;
import com.library.entity.Reader;
import com.library.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class LoanService {
    
    private final LoanRepository loanRepository;
    private final BookService bookService;
    private final ReaderService readerService;
    
    @Autowired
    public LoanService(LoanRepository loanRepository, BookService bookService, ReaderService readerService) {
        this.loanRepository = loanRepository;
        this.bookService = bookService;
        this.readerService = readerService;
    }
    
    // CRUD операции
    public List<Loan> findAll() {
        return loanRepository.findAllWithDetails();
    }
    
    public Optional<Loan> findById(Long id) {
        return loanRepository.findByIdWithDetails(id);
    }
    
    public Loan save(Loan loan) {
        return loanRepository.save(loan);
    }
    
    // Выдача книги
    public Loan lendBook(Long bookId, Long readerId) {
        Book book = bookService.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Книга не найдена с ID: " + bookId));
        
        Reader reader = readerService.findById(readerId)
                .orElseThrow(() -> new RuntimeException("Читатель не найден с ID: " + readerId));
        
        if (!book.isAvailable()) {
            throw new RuntimeException("Книга недоступна для выдачи");
        }
        
        // Создаем займ
        Loan loan = new Loan(book, reader);
        book.decreaseAvailableQuantity();
        
        // Сохраняем изменения
        bookService.save(book);
        return loanRepository.save(loan);
    }
    
    // Возврат книги
    public Loan returnBook(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Займ не найден с ID: " + loanId));
        
        if (loan.isReturned()) {
            throw new RuntimeException("Книга уже возвращена");
        }
        
        loan.returnBook();
        return loanRepository.save(loan);
    }
    
    // Поиск займов
    public List<Loan> findActiveLoans() {
        return loanRepository.findByReturnedFalseWithDetails();
    }
    
    public List<Loan> findReturnedLoans() {
        return loanRepository.findByReturnedTrueWithDetails();
    }
    
    public List<Loan> findOverdueLoans() {
        return loanRepository.findOverdueLoansWithDetails(LocalDate.now());
    }
    
    public List<Loan> findLoansByReader(Long readerId) {
        return loanRepository.findByReaderIdWithDetails(readerId);
    }
    
    public List<Loan> findActiveLoansByReader(Long readerId) {
        return loanRepository.findActiveByReaderId(readerId);
    }
    
    public List<Loan> findLoansByDateRange(LocalDate startDate, LocalDate endDate) {
        return loanRepository.findByLoanDateBetween(startDate, endDate);
    }
    
    // Статистика
    public Long getTotalLoansCount() {
        return loanRepository.countAllLoans();
    }
    
    public Long getActiveLoansCount() {
        return loanRepository.countActiveLoans();
    }
    
    public Long getOverdueLoansCount() {
        return loanRepository.countOverdueLoans(LocalDate.now());
    }
    
    public List<Object[]> getMostPopularBooks() {
        return loanRepository.findMostPopularBooks();
    }
}
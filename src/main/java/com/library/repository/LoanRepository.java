package com.library.repository;

import com.library.entity.Loan;
import com.library.entity.Reader;
import com.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {
    
    // Поиск активных займов
    List<Loan> findByReturnedFalse();
    
    // Поиск возвращенных займов
    List<Loan> findByReturnedTrue();
    
    // Поиск займов по читателю
    List<Loan> findByReader(Reader reader);
    
    // Поиск активных займов по читателю
    List<Loan> findByReaderAndReturnedFalse(Reader reader);
    
    // Поиск займов по книге
    List<Loan> findByBook(Book book);
    
    // Поиск активных займов по книге
    List<Loan> findByBookAndReturnedFalse(Book book);
    
    // Поиск просроченных займов
    @Query("SELECT l FROM Loan l WHERE l.returned = false AND l.dueDate < :currentDate")
    List<Loan> findOverdueLoans(@Param("currentDate") LocalDate currentDate);
    
    // Поиск займов по дате займа
    List<Loan> findByLoanDate(LocalDate loanDate);
    
    // Поиск займов в диапазоне дат
    List<Loan> findByLoanDateBetween(LocalDate startDate, LocalDate endDate);
    
    // Поиск займов с определенной датой возврата
    List<Loan> findByDueDate(LocalDate dueDate);
    
    // Статистика: общее количество займов
    @Query("SELECT COUNT(l) FROM Loan l")
    Long countAllLoans();
    
    // Статистика: количество активных займов
    @Query("SELECT COUNT(l) FROM Loan l WHERE l.returned = false")
    Long countActiveLoans();
    
    // Статистика: количество просроченных займов
    @Query("SELECT COUNT(l) FROM Loan l WHERE l.returned = false AND l.dueDate < :currentDate")
    Long countOverdueLoans(@Param("currentDate") LocalDate currentDate);
    
    // Статистика: самые популярные книги (по количеству займов)
    @Query("SELECT l.book, COUNT(l) as loanCount FROM Loan l " +
           "GROUP BY l.book ORDER BY loanCount DESC")
    List<Object[]> findMostPopularBooks();
    
    // Поиск займов по ID читателя
    @Query("SELECT l FROM Loan l WHERE l.reader.id = :readerId")
    List<Loan> findByReaderId(@Param("readerId") Long readerId);
    
    // Поиск активных займов по ID читателя
    @Query("SELECT l FROM Loan l WHERE l.reader.id = :readerId AND l.returned = false")
    List<Loan> findActiveByReaderId(@Param("readerId") Long readerId);
    
    // Поиск займа по ID с загрузкой связанных сущностей
    @Query("SELECT l FROM Loan l JOIN FETCH l.book JOIN FETCH l.reader WHERE l.id = :id")
    Optional<Loan> findByIdWithDetails(@Param("id") Long id);
    
    // Поиск всех займов с загрузкой связанных сущностей
    @Query("SELECT l FROM Loan l JOIN FETCH l.book JOIN FETCH l.reader")
    List<Loan> findAllWithDetails();
    
    // Поиск активных займов с загрузкой связанных сущностей
    @Query("SELECT l FROM Loan l JOIN FETCH l.book JOIN FETCH l.reader WHERE l.returned = false")
    List<Loan> findByReturnedFalseWithDetails();
    
    // Поиск возвращенных займов с загрузкой связанных сущностей
    @Query("SELECT l FROM Loan l JOIN FETCH l.book JOIN FETCH l.reader WHERE l.returned = true")
    List<Loan> findByReturnedTrueWithDetails();
    
    // Поиск просроченных займов с загрузкой связанных сущностей
    @Query("SELECT l FROM Loan l JOIN FETCH l.book JOIN FETCH l.reader WHERE l.returned = false AND l.dueDate < :currentDate")
    List<Loan> findOverdueLoansWithDetails(@Param("currentDate") LocalDate currentDate);
    
    // Поиск займов по ID читателя с загрузкой связанных сущностей
    @Query("SELECT l FROM Loan l JOIN FETCH l.book JOIN FETCH l.reader WHERE l.reader.id = :readerId")
    List<Loan> findByReaderIdWithDetails(@Param("readerId") Long readerId);
}
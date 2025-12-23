package com.library.repository;

import com.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
    // Поиск по ISBN
    Optional<Book> findByIsbn(String isbn);
    
    // Поиск по названию (игнорируя регистр)
    List<Book> findByTitleContainingIgnoreCase(String title);
    
    // Поиск по автору (игнорируя регистр)
    List<Book> findByAuthorContainingIgnoreCase(String author);
    
    // Поиск доступных книг
    List<Book> findByAvailableQuantityGreaterThan(Integer quantity);
    
    // Поиск доступных книг (упрощенный метод)
    @Query("SELECT b FROM Book b WHERE b.availableQuantity > 0")
    List<Book> findAvailableBooks();
    
    // Комплексный поиск по названию, автору или ISBN
    @Query("SELECT b FROM Book b WHERE " +
           "LOWER(b.title) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(b.author) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(b.isbn) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Book> searchBooks(@Param("searchTerm") String searchTerm);
    
    // Поиск по году издания
    List<Book> findByPublicationYear(Integer year);
    
    // Поиск книг с определенным количеством экземпляров
    List<Book> findByTotalQuantity(Integer quantity);
    
    // Статистика: количество всех книг
    @Query("SELECT COUNT(b) FROM Book b")
    Long countAllBooks();
    
    // Статистика: количество доступных книг
    @Query("SELECT COUNT(b) FROM Book b WHERE b.availableQuantity > 0")
    Long countAvailableBooks();
}
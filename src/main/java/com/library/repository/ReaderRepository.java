package com.library.repository;

import com.library.entity.Reader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReaderRepository extends JpaRepository<Reader, Long> {
    
    // Поиск по номеру читательского билета
    Optional<Reader> findByLibraryCardNumber(String libraryCardNumber);
    
    // Поиск по имени (игнорируя регистр)
    List<Reader> findByFullNameContainingIgnoreCase(String fullName);
    
    // Поиск по контактной информации
    List<Reader> findByContactInfoContainingIgnoreCase(String contactInfo);
    
    // Комплексный поиск по имени или номеру карты
    @Query("SELECT r FROM Reader r WHERE " +
           "LOWER(r.fullName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(r.libraryCardNumber) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Reader> searchReaders(@Param("searchTerm") String searchTerm);
    
    // Проверка существования читателя по номеру карты
    boolean existsByLibraryCardNumber(String libraryCardNumber);
    
    // Поиск читателей с активными займами
    @Query("SELECT DISTINCT r FROM Reader r JOIN r.loans l WHERE l.returned = false")
    List<Reader> findReadersWithActiveLoans();
    
    // Статистика: общее количество читателей
    @Query("SELECT COUNT(r) FROM Reader r")
    Long countAllReaders();
    
    // Статистика: читатели с активными займами
    @Query("SELECT COUNT(DISTINCT r) FROM Reader r JOIN r.loans l WHERE l.returned = false")
    Long countReadersWithActiveLoans();
}
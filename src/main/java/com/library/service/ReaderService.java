package com.library.service;

import com.library.entity.Reader;
import com.library.repository.ReaderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class ReaderService {
    
    private final ReaderRepository readerRepository;
    
    @Autowired
    public ReaderService(ReaderRepository readerRepository) {
        this.readerRepository = readerRepository;
    }
    
    // CRUD операции
    public List<Reader> findAll() {
        return readerRepository.findAll();
    }
    
    public Optional<Reader> findById(Long id) {
        return readerRepository.findById(id);
    }
    
    public Reader save(Reader reader) {
        // Генерируем номер карты если его нет
        if (reader.getLibraryCardNumber() == null || reader.getLibraryCardNumber().isEmpty()) {
            reader.setLibraryCardNumber(generateUniqueCardNumber());
        }
        return readerRepository.save(reader);
    }
    
    public void deleteById(Long id) {
        readerRepository.deleteById(id);
    }
    
    // Поиск
    public Optional<Reader> findByCardNumber(String cardNumber) {
        return readerRepository.findByLibraryCardNumber(cardNumber);
    }
    
    public List<Reader> searchByName(String name) {
        return readerRepository.findByFullNameContainingIgnoreCase(name);
    }
    
    public List<Reader> searchReaders(String searchTerm) {
        return readerRepository.searchReaders(searchTerm);
    }
    
    public List<Reader> findReadersWithActiveLoans() {
        return readerRepository.findReadersWithActiveLoans();
    }
    
    // Генерация уникального номера карты
    public String generateUniqueCardNumber() {
        String cardNumber;
        do {
            // Генерируем номер формата LIB-XXXXXX
            cardNumber = "LIB-" + String.format("%06d", 
                (int)(Math.random() * 1000000));
        } while (readerRepository.existsByLibraryCardNumber(cardNumber));
        
        return cardNumber;
    }
    
    // Бизнес-логика
    public Reader updateReader(Long id, Reader updatedReader) {
        return readerRepository.findById(id)
                .map(reader -> {
                    reader.setFullName(updatedReader.getFullName());
                    reader.setContactInfo(updatedReader.getContactInfo());
                    // Номер карты не обновляем для безопасности
                    return readerRepository.save(reader);
                })
                .orElseThrow(() -> new RuntimeException("Читатель не найден с ID: " + id));
    }
    
    // Статистика
    public Long getTotalReadersCount() {
        return readerRepository.countAllReaders();
    }
    
    public Long getActiveReadersCount() {
        return readerRepository.countReadersWithActiveLoans();
    }
}
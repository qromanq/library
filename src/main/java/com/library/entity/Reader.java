package com.library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "readers")
public class Reader {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Полное имя обязательно")
    @Column(nullable = false)
    private String fullName;
    
    @NotBlank(message = "Контактная информация обязательна")
    @Column(nullable = false)
    private String contactInfo;
    
    @Column(unique = true, nullable = false)
    private String libraryCardNumber;
    
    @OneToMany(mappedBy = "reader", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Loan> loans = new ArrayList<>();
    
    // Конструкторы
    public Reader() {}
    
    public Reader(String fullName, String contactInfo) {
        this.fullName = fullName;
        this.contactInfo = contactInfo;
    }
    
    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getFullName() {
        return fullName;
    }
    
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    
    public String getContactInfo() {
        return contactInfo;
    }
    
    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }
    
    public String getLibraryCardNumber() {
        return libraryCardNumber;
    }
    
    public void setLibraryCardNumber(String libraryCardNumber) {
        this.libraryCardNumber = libraryCardNumber;
    }
    
    public List<Loan> getLoans() {
        return loans;
    }
    
    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }
    
    // Бизнес-методы
    public List<Loan> getActiveLoans() {
        return loans.stream()
                .filter(loan -> !loan.isReturned())
                .toList();
    }
    
    public int getActiveLoanCount() {
        return getActiveLoans().size();
    }
    
    @Override
    public String toString() {
        return "Reader{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", contactInfo='" + contactInfo + '\'' +
                ", libraryCardNumber='" + libraryCardNumber + '\'' +
                '}';
    }
}
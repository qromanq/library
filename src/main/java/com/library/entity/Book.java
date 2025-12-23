package com.library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "books")
public class Book {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Название книги обязательно")
    @Column(nullable = false)
    private String title;
    
    @NotBlank(message = "Автор обязателен")
    @Column(nullable = false)
    private String author;
    
    @NotBlank(message = "ISBN обязателен")
    @Column(nullable = false, unique = true)
    private String isbn;
    
    @NotNull(message = "Год издания обязателен")
    @Min(value = 1000, message = "Год издания должен быть больше 1000")
    @Column(nullable = false)
    private Integer publicationYear;
    
    @NotNull(message = "Общее количество обязательно")
    @Min(value = 0, message = "Общее количество не может быть отрицательным")
    @Column(nullable = false)
    private Integer totalQuantity;
    
    @NotNull(message = "Доступное количество обязательно")
    @Min(value = 0, message = "Доступное количество не может быть отрицательным")
    @Column(nullable = false)
    private Integer availableQuantity;
    
    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Loan> loans = new ArrayList<>();
    
    // Конструкторы
    public Book() {}
    
    public Book(String title, String author, String isbn, Integer publicationYear, Integer totalQuantity) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.totalQuantity = totalQuantity;
        this.availableQuantity = totalQuantity;
    }
    
    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public Integer getPublicationYear() {
        return publicationYear;
    }
    
    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }
    
    public Integer getTotalQuantity() {
        return totalQuantity;
    }
    
    public void setTotalQuantity(Integer totalQuantity) {
        this.totalQuantity = totalQuantity;
    }
    
    public Integer getAvailableQuantity() {
        return availableQuantity;
    }
    
    public void setAvailableQuantity(Integer availableQuantity) {
        this.availableQuantity = availableQuantity;
    }
    
    public List<Loan> getLoans() {
        return loans;
    }
    
    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }
    
    // Бизнес-методы
    public boolean isAvailable() {
        return availableQuantity > 0;
    }
    
    public void decreaseAvailableQuantity() {
        if (availableQuantity > 0) {
            availableQuantity--;
        }
    }
    
    public void increaseAvailableQuantity() {
        if (availableQuantity < totalQuantity) {
            availableQuantity++;
        }
    }
    
    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", publicationYear=" + publicationYear +
                ", totalQuantity=" + totalQuantity +
                ", availableQuantity=" + availableQuantity +
                '}';
    }
}
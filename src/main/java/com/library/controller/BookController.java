package com.library.controller;

import com.library.entity.Book;
import com.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {
    
    private final BookService bookService;
    
    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }
    
    // Список всех книг
    @GetMapping
    public String listBooks(@RequestParam(required = false) String search, Model model) {
        List<Book> books;
        
        if (search != null && !search.trim().isEmpty()) {
            books = bookService.searchBooks(search.trim());
            model.addAttribute("search", search);
        } else {
            books = bookService.findAll();
        }
        
        model.addAttribute("books", books);
        return "books/list";
    }
    
    // Показать форму добавления книги
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        return "books/form";
    }
    
    // Добавить новую книгу
    @PostMapping
    public String addBook(@Valid @ModelAttribute Book book, 
                         BindingResult result, 
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "books/form";
        }
        
        try {
            bookService.save(book);
            redirectAttributes.addFlashAttribute("success", "Книга успешно добавлена");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка при добавлении книги: " + e.getMessage());
        }
        
        return "redirect:/books";
    }
    
    // Показать детали книги
    @GetMapping("/{id}")
    public String showBook(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id)
                .orElseThrow(() -> new RuntimeException("Книга не найдена"));
        model.addAttribute("book", book);
        return "books/details";
    }
    
    // Показать форму редактирования
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id)
                .orElseThrow(() -> new RuntimeException("Книга не найдена"));
        model.addAttribute("book", book);
        return "books/form";
    }
    
    // Обновить книгу
    @PostMapping("/{id}")
    public String updateBook(@PathVariable Long id, 
                           @Valid @ModelAttribute Book book, 
                           BindingResult result, 
                           RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "books/form";
        }
        
        try {
            bookService.updateBook(id, book);
            redirectAttributes.addFlashAttribute("success", "Книга успешно обновлена");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка при обновлении книги: " + e.getMessage());
        }
        
        return "redirect:/books";
    }
    
    // Удалить книгу
    @PostMapping("/{id}/delete")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            bookService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Книга успешно удалена");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка при удалении книги: " + e.getMessage());
        }
        
        return "redirect:/books";
    }
}
package com.library.controller;

import com.library.entity.Loan;
import com.library.service.LoanService;
import com.library.service.BookService;
import com.library.service.ReaderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/loans")
public class LoanController {
    
    private final LoanService loanService;
    private final BookService bookService;
    private final ReaderService readerService;
    
    @Autowired
    public LoanController(LoanService loanService, BookService bookService, ReaderService readerService) {
        this.loanService = loanService;
        this.bookService = bookService;
        this.readerService = readerService;
    }
    
    // Список всех займов
    @GetMapping
    public String listLoans(@RequestParam(required = false) String filter, Model model) {
        List<Loan> loans;
        
        switch (filter != null ? filter : "all") {
            case "active":
                loans = loanService.findActiveLoans();
                break;
            case "overdue":
                loans = loanService.findOverdueLoans();
                break;
            case "returned":
                loans = loanService.findReturnedLoans();
                break;
            default:
                loans = loanService.findAll();
        }
        
        model.addAttribute("loans", loans);
        model.addAttribute("filter", filter);
        return "loans/list";
    }
    
    // Показать форму выдачи книги
    @GetMapping("/new")
    public String showLendForm(Model model) {
        model.addAttribute("books", bookService.findAvailableBooks());
        model.addAttribute("readers", readerService.findAll());
        return "loans/lend-form";
    }
    
    // Выдать книгу
    @PostMapping("/lend")
    public String lendBook(@RequestParam Long bookId, 
                          @RequestParam Long readerId, 
                          RedirectAttributes redirectAttributes) {
        try {
            loanService.lendBook(bookId, readerId);
            redirectAttributes.addFlashAttribute("success", "Книга успешно выдана");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка при выдаче книги: " + e.getMessage());
        }
        
        return "redirect:/loans";
    }
    
    // Вернуть книгу
    @PostMapping("/{id}/return")
    public String returnBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            loanService.returnBook(id);
            redirectAttributes.addFlashAttribute("success", "Книга успешно возвращена");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка при возврате книги: " + e.getMessage());
        }
        
        return "redirect:/loans";
    }
    
    // Показать детали займа
    @GetMapping("/{id}")
    public String showLoan(@PathVariable Long id, Model model) {
        Loan loan = loanService.findById(id)
                .orElseThrow(() -> new RuntimeException("Займ не найден"));
        model.addAttribute("loan", loan);
        return "loans/details";
    }
    
    // Займы конкретного читателя
    @GetMapping("/reader/{readerId}")
    public String showReaderLoans(@PathVariable Long readerId, Model model) {
        List<Loan> loans = loanService.findLoansByReader(readerId);
        model.addAttribute("loans", loans);
        model.addAttribute("reader", readerService.findById(readerId).orElse(null));
        return "loans/reader-loans";
    }
}
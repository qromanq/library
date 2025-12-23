package com.library.controller;

import com.library.service.BookService;
import com.library.service.ReaderService;
import com.library.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/reports")
public class ReportsController {
    
    private final BookService bookService;
    private final ReaderService readerService;
    private final LoanService loanService;
    
    @Autowired
    public ReportsController(BookService bookService, ReaderService readerService, LoanService loanService) {
        this.bookService = bookService;
        this.readerService = readerService;
        this.loanService = loanService;
    }
    
    @GetMapping
    public String showDashboard(Model model) {
        // Общая статистика
        model.addAttribute("totalBooks", bookService.getTotalBooksCount());
        model.addAttribute("availableBooks", bookService.getAvailableBooksCount());
        model.addAttribute("totalReaders", readerService.getTotalReadersCount());
        model.addAttribute("activeReaders", readerService.getActiveReadersCount());
        model.addAttribute("totalLoans", loanService.getTotalLoansCount());
        model.addAttribute("activeLoans", loanService.getActiveLoansCount());
        model.addAttribute("overdueLoans", loanService.getOverdueLoansCount());
        
        // Популярные книги
        List<Object[]> popularBooks = loanService.getMostPopularBooks();
        model.addAttribute("popularBooks", popularBooks);
        
        return "reports/dashboard";
    }
}
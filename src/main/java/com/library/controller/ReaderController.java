package com.library.controller;

import com.library.entity.Reader;
import com.library.service.ReaderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/readers")
public class ReaderController {
    
    private final ReaderService readerService;
    
    @Autowired
    public ReaderController(ReaderService readerService) {
        this.readerService = readerService;
    }
    
    // Список всех читателей
    @GetMapping
    public String listReaders(@RequestParam(required = false) String search, Model model) {
        List<Reader> readers;
        
        if (search != null && !search.trim().isEmpty()) {
            readers = readerService.searchReaders(search.trim());
            model.addAttribute("search", search);
        } else {
            readers = readerService.findAll();
        }
        
        model.addAttribute("readers", readers);
        return "readers/list";
    }
    
    // Показать форму регистрации читателя
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("reader", new Reader());
        return "readers/form";
    }
    
    // Зарегистрировать нового читателя
    @PostMapping
    public String addReader(@Valid @ModelAttribute Reader reader, 
                          BindingResult result, 
                          RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "readers/form";
        }
        
        try {
            readerService.save(reader);
            redirectAttributes.addFlashAttribute("success", "Читатель успешно зарегистрирован");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка при регистрации: " + e.getMessage());
        }
        
        return "redirect:/readers";
    }
    
    // Показать детали читателя
    @GetMapping("/{id}")
    public String showReader(@PathVariable Long id, Model model) {
        Reader reader = readerService.findById(id)
                .orElseThrow(() -> new RuntimeException("Читатель не найден"));
        model.addAttribute("reader", reader);
        return "readers/details";
    }
    
    // Показать форму редактирования
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Reader reader = readerService.findById(id)
                .orElseThrow(() -> new RuntimeException("Читатель не найден"));
        model.addAttribute("reader", reader);
        return "readers/form";
    }
    
    // Обновить данные читателя
    @PostMapping("/{id}")
    public String updateReader(@PathVariable Long id, 
                             @Valid @ModelAttribute Reader reader, 
                             BindingResult result, 
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "readers/form";
        }
        
        try {
            readerService.updateReader(id, reader);
            redirectAttributes.addFlashAttribute("success", "Данные читателя успешно обновлены");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка при обновлении: " + e.getMessage());
        }
        
        return "redirect:/readers";
    }
    
    // Удалить читателя
    @PostMapping("/{id}/delete")
    public String deleteReader(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            readerService.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Читатель успешно удален");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка при удалении: " + e.getMessage());
        }
        
        return "redirect:/readers";
    }
}
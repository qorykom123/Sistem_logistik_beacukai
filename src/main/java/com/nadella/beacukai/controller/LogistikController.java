package com.nadella.beacukai.controller;

import com.nadella.beacukai.model.Logistik;
import com.nadella.beacukai.service.LogistikService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/barang")
public class LogistikController {

    private final LogistikService logistikService;

    public LogistikController(LogistikService logistikService) {
        this.logistikService = logistikService;
    }

    // LIST + SEARCH
    @GetMapping
    public String list(
            @RequestParam(required = false) String keyword,
            Model model
    ) {

        if (keyword != null && !keyword.isBlank()) {
            model.addAttribute("list", logistikService.findByKode(keyword));
        } else {
            model.addAttribute("list", logistikService.findAll());
        }

        model.addAttribute("keyword", keyword);
        return "barang/list";
    }

    @GetMapping("/tambah")
    public String tambahForm(Model model) {
        model.addAttribute("logistik", new Logistik());
        return "barang/form";
    }

    @PostMapping("/simpan")
    public String simpan(
            @Valid @ModelAttribute Logistik logistik,
            BindingResult result,
            RedirectAttributes redirectAttributes
    ) {
        if (result.hasErrors()) {
            return "barang/form";
        }

        logistikService.save(logistik);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Data logistik berhasil disimpan"
        );

        return "redirect:/barang";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable String id, Model model) {
        model.addAttribute("logistik", logistikService.findById(id));
        return "barang/form";
    }

    @GetMapping("/hapus/{id}")
    public String hapus(
            @PathVariable String id,
            RedirectAttributes redirectAttributes
    ) {

        logistikService.delete(id);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Data logistik berhasil dihapus"
        );

        return "redirect:/barang";
    }
}

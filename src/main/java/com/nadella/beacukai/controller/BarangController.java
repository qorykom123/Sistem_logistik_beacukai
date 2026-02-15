package com.nadella.beacukai.controller;

import com.nadella.beacukai.model.Barang;
import com.nadella.beacukai.service.BarangService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/barang")
public class BarangController {

    private final BarangService barangService;

    public BarangController(BarangService barangService) {
        this.barangService = barangService;
    }

    // CREATE
    @PostMapping
    public Barang tambahBarang(@RequestBody Barang barang) {
        return barangService.simpanBarang(barang);
    }

    // READ ALL
    @GetMapping
    public List<Barang> getSemuaBarang() {
        return barangService.getSemuaBarang();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Barang getBarangById(@PathVariable String id) {
        return barangService.getBarangById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Barang updateBarang(
            @PathVariable String id,
            @RequestBody Barang barang
    ) {
        return barangService.updateBarang(id, barang);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void hapusBarang(@PathVariable String id) {
        barangService.hapusBarang(id);
    }
}

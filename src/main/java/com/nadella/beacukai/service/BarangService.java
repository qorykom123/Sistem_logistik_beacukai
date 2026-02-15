package com.nadella.beacukai.service;

import com.nadella.beacukai.model.Barang;
import com.nadella.beacukai.repository.BarangRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BarangService {

    private final BarangRepository barangRepository;

    public BarangService(BarangRepository barangRepository) {
        this.barangRepository = barangRepository;
    }

    // CREATE
    public Barang simpanBarang(Barang barang) {
        return barangRepository.save(barang);
    }

    // READ ALL
    public List<Barang> getSemuaBarang() {
        return barangRepository.findAll();
    }

    // READ BY ID
    public Barang getBarangById(String id) {
        return barangRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Barang tidak ditemukan"));
    }

    // UPDATE
    public Barang updateBarang(String id, Barang barangBaru) {
        Barang barang = getBarangById(id);
        barang.setNama(barangBaru.getNama());
        barang.setJumlah(barangBaru.getJumlah());
        barang.setHarga(barangBaru.getHarga());
        return barangRepository.save(barang);
    }

    // DELETE
    public void hapusBarang(String id) {
        barangRepository.deleteById(id);
    }
}

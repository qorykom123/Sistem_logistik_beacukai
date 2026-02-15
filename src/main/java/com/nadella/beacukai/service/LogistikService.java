package com.nadella.beacukai.service;

import com.nadella.beacukai.model.Logistik;
import com.nadella.beacukai.repository.LogistikRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogistikService {

    private final LogistikRepository repo;

    public LogistikService(LogistikRepository repo) {
        this.repo = repo;
    }

    public List<Logistik> findAll() {
        return repo.findAll();
    }

    public void save(Logistik logistik) {
        repo.save(logistik);
    }

    public Logistik findById(String id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(String id) {
        repo.deleteById(id);
    }

    // SEARCH
    public List<Logistik> findByKode(String kode) {
        return repo.findByKodeLogistikContainingIgnoreCase(kode);
    }
}

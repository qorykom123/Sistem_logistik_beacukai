package com.nadella.beacukai.service;

import com.nadella.beacukai.repository.LogistikRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final LogistikRepository logistikRepository;

    public DashboardService(LogistikRepository logistikRepository) {
        this.logistikRepository = logistikRepository;
    }

    public long totalImpor() {
        return logistikRepository.countByJenisKegiatan("Impor");
    }

    public long totalEkspor() {
        return logistikRepository.countByJenisKegiatan("Ekspor");
    }

    public long jalurHijau() {
        return logistikRepository.countByJalur("Hijau");
    }

    public long jalurKuning() {
        return logistikRepository.countByJalur("Kuning");
    }

    public long jalurMerah() {
        return logistikRepository.countByJalur("Merah");
    }
}

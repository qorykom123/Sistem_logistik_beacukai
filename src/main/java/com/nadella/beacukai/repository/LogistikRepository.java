package com.nadella.beacukai.repository;

import com.nadella.beacukai.model.Logistik;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface LogistikRepository extends MongoRepository<Logistik, String> {

     List<Logistik> findByKodeLogistikContainingIgnoreCase(String kodeLogistik);

    long countByJenisKegiatan(String jenisKegiatan);   // Impor / Ekspor
    long countByJalur(String jalur);                    // Hijau / Kuning / Merah
}

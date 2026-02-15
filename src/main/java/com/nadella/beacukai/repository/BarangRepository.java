package com.nadella.beacukai.repository;

import com.nadella.beacukai.model.Barang;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BarangRepository extends MongoRepository<Barang, String> {
    // TIDAK ADA SEARCH
}

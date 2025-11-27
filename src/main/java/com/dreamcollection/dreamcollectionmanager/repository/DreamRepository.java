package com.dreamcollection.dreamcollectionmanager.repository;

import com.dreamcollection.dreamcollectionmanager.model.Dream;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDate;
import java.util.List;

public interface DreamRepository extends MongoRepository<Dream, String> {
    List<Dream> findByDreamDateAfter(LocalDate date);
    List<Dream> findByTypeAndIntensityGreaterThan(String type, Integer level);
    List<Dream> findByTitleStartingWith(String prefix);



}

package com.dreamcollection.dreamcollectionmanager.service;

import com.dreamcollection.dreamcollectionmanager.exception.DreamNotFoundException;
import com.dreamcollection.dreamcollectionmanager.model.Dream;
import com.dreamcollection.dreamcollectionmanager.repository.DreamRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DreamService {
    private final DreamRepository dreamRepository;

    public DreamService(DreamRepository dreamRepository) {
        this.dreamRepository = dreamRepository;
    }
    public Dream createDream(Dream dream){
        return dreamRepository.save(dream);
    }
    public List<Dream>  getAllDreams(){
        return dreamRepository.findAll();
    }
    public Dream getDreamById(String id){
        return dreamRepository.findById(id)
                .orElseThrow(()-> new DreamNotFoundException("Dream not found"));
    }
    public Dream updateDream(String id, Dream dream){
        Dream existingDream = dreamRepository.findById(id)
                .orElseThrow(()-> new DreamNotFoundException("Dream not found"));
        existingDream.setType(dream.getType());
        existingDream.setTitle(dream.getTitle());
        existingDream.setIntensity(dream.getIntensity());
        existingDream.setDreamDate(dream.getDreamDate());
        return dreamRepository.save(existingDream);
    }
    public void deleteDream(String id){
        if (!dreamRepository.existsById(id)){
            throw  new DreamNotFoundException("Dream not found");
        }
        dreamRepository.deleteById(id);
    }
    public List<Dream> findByDreamDateAfter(LocalDate date){
        return dreamRepository.findByDreamDateAfter(date);
    }
    public List<Dream> findByTypeAndIntensityGreaterThan(String type, Integer level){
        return dreamRepository.findByTypeAndIntensityGreaterThan(type, level);

    }
    public  List<Dream> findByTitleStartingWith(String prefix){
        return dreamRepository.findByTitleStartingWith(prefix);
    }
}

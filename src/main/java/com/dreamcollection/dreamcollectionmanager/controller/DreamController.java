package com.dreamcollection.dreamcollectionmanager.controller;

import com.dreamcollection.dreamcollectionmanager.service.DreamService;
import com.dreamcollection.dreamcollectionmanager.model.Dream;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/dreams")
public class DreamController {
    @Autowired
    DreamService dreamService;

    @PostMapping
    public ResponseEntity<Dream> addDream(@RequestBody Dream dream) {
        return ResponseEntity.ok(dreamService.createDream(dream));
    }

    @GetMapping
    public List<Dream> getAllDreams() {
        return dreamService.getAllDreams();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dream> getDreamById(@PathVariable String id) {
        return ResponseEntity.ok(dreamService.getDreamById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Dream> updateDream(@PathVariable String id, @RequestBody Dream dream) {
        Dream existingDream = dreamService.updateDream(id, dream);
        return ResponseEntity.ok(existingDream);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDream(@PathVariable String id) {
        dreamService.deleteDream(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/date")
    public List<Dream> findByDreamDateAfter(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return dreamService.findByDreamDateAfter(date);
    }

    @GetMapping("/dreams")
    public List<Dream> findByTypeAndIntensityGreaterThan(@RequestParam String type, @RequestParam Integer level) {
        return dreamService.findByTypeAndIntensityGreaterThan(type, level);
    }
    @GetMapping("/title")
    public  List<Dream> findByTitleStartingWith(@RequestParam String prefix){
        return dreamService.findByTitleStartingWith(prefix);
    }
}

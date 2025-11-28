package com.dreamcollection.dreamcollectionmanager;

import com.dreamcollection.dreamcollectionmanager.model.Dream;
import com.dreamcollection.dreamcollectionmanager.model.Emotion;
import com.dreamcollection.dreamcollectionmanager.repository.DreamRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class DreamCollectionManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(DreamCollectionManagerApplication.class, args);
    }
    @Bean
    CommandLineRunner init(DreamRepository dreamRepository) {
        return args -> {
            if (dreamRepository.count() == 0) {

                Emotion testEmotion = new Emotion();
                testEmotion.setMood("Excited");
                testEmotion.setDescription("Freedom və uçuş hissi çox güclü idi.");

                Dream testDream = new Dream();
                testDream.setTitle("Flying Over the City");
                testDream.setDreamDate(LocalDate.of(2025, 2, 10));
                testDream.setType("Lucid");
                testDream.setIntensity(8);
                testDream.setEmotion(testEmotion);

                dreamRepository.save(testDream);

                System.out.println("✅ Başlanğıc Test Dream Yaradıldı!");
                System.out.println("Test üçün POSTMAN-dan GET http://localhost:8080/api/dreams sorğusunu göndərin.");
            }
        };
    }
}

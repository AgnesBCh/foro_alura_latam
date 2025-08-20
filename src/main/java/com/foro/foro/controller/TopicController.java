package com.foro.foro.controller;
import com.foro.foro.model.Topic;
import com.foro.foro.repository.TopicRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//
@RestController
@RequestMapping("/topics")
public class TopicController {

    private final TopicRepository repository;

    public TopicController(TopicRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Topic> getAllTopics() {
        return repository.findAll();
    }

    @PostMapping
    public Topic createTopic(@RequestBody Topic topic) {
        return repository.save(topic);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTopic(@PathVariable Long id) {
        return repository.findById(id)
                .map(topic -> {
                    repository.delete(topic);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}

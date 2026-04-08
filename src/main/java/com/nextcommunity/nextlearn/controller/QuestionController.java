package com.nextcommunity.nextlearn.controller;

import com.nextcommunity.nextlearn.entity.Question;
import com.nextcommunity.nextlearn.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
@PreAuthorize("hasRole('CHEF_SERVICE')")
public class QuestionController {

    private final QuestionRepository questionRepo;

    @GetMapping("/competence/{competenceId}")
    public List<Question> getByCompetence(@PathVariable Long competenceId) {
        return questionRepo.findByCompetenceId(competenceId);
    }

    @PostMapping
    public ResponseEntity<Question> create(@RequestBody Question question) {
        return ResponseEntity.ok(questionRepo.save(question));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Question> update(@PathVariable Long id, @RequestBody Question question) {
        Question existing = questionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Question introuvable"));
        existing.setContenu(question.getContenu());
        existing.setType(question.getType());
        existing.setBonneReponse(question.getBonneReponse());
        existing.setDifficulte(question.getDifficulte());
        existing.setCompetenceId(question.getCompetenceId());
        return ResponseEntity.ok(questionRepo.save(existing));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        questionRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

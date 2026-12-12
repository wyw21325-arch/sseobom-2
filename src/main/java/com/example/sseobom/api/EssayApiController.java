package com.example.sseobom.api;

import com.example.sseobom.dto.EssayDto.EssayForm;
import com.example.sseobom.dto.EssayDto.WordForm;
import com.example.sseobom.entity.EssayEntity.Essay;
import com.example.sseobom.entity.EssayEntity.Word;
import com.example.sseobom.service.EssayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// REST API 컨트롤러를 이 파일 하나에 모았다 (작문 + 단어)
@RestController
public class EssayApiController {

    @Autowired
    private EssayService essayService;

    // ---------- 작문 ----------

    @GetMapping("/api/essays")
    public List<Essay> index() {
        return essayService.index();
    }

    @GetMapping("/api/essays/{id}")
    public Essay show(@PathVariable Long id) {
        return essayService.show(id);
    }

    @PostMapping("/api/essays")
    public ResponseEntity<Essay> create(@RequestBody EssayForm form) {
        Essay created = essayService.create(form);
        return (created != null)
                ? ResponseEntity.status(HttpStatus.OK).body(created)
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    @PatchMapping("/api/essays/{id}")
    public ResponseEntity<Essay> update(@PathVariable Long id, @RequestBody EssayForm form) {
        Essay updated = essayService.update(id, form);
        return (updated != null)
                ? ResponseEntity.status(HttpStatus.OK).body(updated)
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    @DeleteMapping("/api/essays/{id}")
    public ResponseEntity<Essay> delete(@PathVariable Long id) {
        Essay deleted = essayService.delete(id);
        return (deleted != null)
                ? ResponseEntity.status(HttpStatus.NO_CONTENT).build()
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    // ---------- 단어 ----------

    @GetMapping("/api/essays/{essayId}/words")
    public List<Word> words(@PathVariable Long essayId) {
        return essayService.words(essayId);
    }

    @PostMapping("/api/words")
    public ResponseEntity<Word> createWord(@RequestBody WordForm form) {
        Word created = essayService.createWord(form);
        return (created != null)
                ? ResponseEntity.status(HttpStatus.OK).body(created)
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    @DeleteMapping("/api/words/{id}")
    public ResponseEntity<Word> deleteWord(@PathVariable Long id) {
        Word deleted = essayService.deleteWord(id);
        return (deleted != null)
                ? ResponseEntity.status(HttpStatus.NO_CONTENT).build()
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }
}

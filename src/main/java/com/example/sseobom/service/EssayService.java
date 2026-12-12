package com.example.sseobom.service;

import com.example.sseobom.dto.EssayDto.EssayForm;
import com.example.sseobom.dto.EssayDto.WordForm;
import com.example.sseobom.entity.EssayEntity.Essay;
import com.example.sseobom.entity.EssayEntity.Word;
import com.example.sseobom.repository.SseobomRepository.EssayRepository;
import com.example.sseobom.repository.SseobomRepository.WordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EssayService {

    @Autowired
    private EssayRepository essayRepository;

    @Autowired
    private WordRepository wordRepository;

    public List<Essay> index() {
        return index(null);
    }
    public List<Essay> index(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return essayRepository.findAllByOrderByIdAsc();
        }
        String trimmed = keyword.trim();
        return essayRepository.findByTitleContainingIgnoreCaseOrTopicContainingIgnoreCaseOrderByIdAsc(trimmed, trimmed);
    }

    public Essay show(Long id) {
        return essayRepository.findById(id).orElse(null);
    }

    public Essay create(EssayForm form) {
        Essay entity = form.toEntity();
        if (entity.getId() != null) {
            return null;
        }
        return essayRepository.save(entity);
    }

    public Essay update(Long id, EssayForm form) {
        Essay entity = form.toEntity();
        Essay target = essayRepository.findById(id).orElse(null);

        if (target == null || !id.equals(entity.getId())) {
            return null;
        }
        return essayRepository.save(entity);
    }

    public Essay delete(Long id) {
        Essay target = essayRepository.findById(id).orElse(null);
        if (target == null) {
            return null;
        }

        wordRepository.deleteAll(wordRepository.findByEssayIdOrderByIdAsc(id));
        essayRepository.delete(target);
        return target;
    }

    public List<Word> words(Long essayId) {
        return wordRepository.findByEssayIdOrderByIdAsc(essayId);
    }

    public Word createWord(WordForm form) {
        Word word = form.toEntity();
        if (word.getId() != null) {
            return null;
        }
        return wordRepository.save(word);
    }

    public List<Word> createWords(Long essayId, String partOfSpeech, String bulk) {
        List<Word> saved = new ArrayList<>();
        if (bulk == null) {
            return saved;
        }
        for (String line : bulk.split("\\R")) {
            String[] parts = line.split("=", 2);
            if (parts.length < 2) {
                continue;
            }
            String korean = parts[0].trim();
            String meaning = parts[1].trim();
            if (korean.isEmpty() || meaning.isEmpty()) {
                continue;
            }
            saved.add(wordRepository.save(new Word(null, essayId, korean, partOfSpeech, meaning)));
        }
        return saved;
    }

    public Word deleteWord(Long id) {
        Word target = wordRepository.findById(id).orElse(null);
        if (target == null) {
            return null;
        }
        wordRepository.delete(target);
        return target;
    }
}
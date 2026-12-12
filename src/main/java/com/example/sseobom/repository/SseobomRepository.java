package com.example.sseobom.repository;

import com.example.sseobom.entity.EssayEntity.Essay;
import com.example.sseobom.entity.EssayEntity.Word;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface SseobomRepository {

    interface EssayRepository extends CrudRepository<Essay, Long> {

        List<Essay> findAllByOrderByIdAsc();

        List<Essay> findByTitleContainingIgnoreCaseOrTopicContainingIgnoreCaseOrderByIdAsc(String titleKeyword, String topicKeyword);
    }

    interface WordRepository extends CrudRepository<Word, Long> {

        List<Word> findByEssayIdOrderByIdAsc(Long essayId);
    }
}
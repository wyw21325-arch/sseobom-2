package com.example.sseobom.dto;

import com.example.sseobom.entity.EssayEntity.Essay;
import com.example.sseobom.entity.EssayEntity.Word;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

// DTO 2개를 이 파일 하나에 모았다
public class EssayDto {

    // 작문 폼 / API 요청
    @NoArgsConstructor
    @AllArgsConstructor
    @Setter
    @ToString
    public static class EssayForm {
        private Long id;
        private String title;
        private String topic;
        private String question;
        private String content;

        public Essay toEntity() {
            return new Essay(id, title, topic, question, content);
        }
    }

    // 단어 폼 / API 요청
    @NoArgsConstructor
    @AllArgsConstructor
    @Setter
    @ToString
    public static class WordForm {
        private Long id;
        private Long essayId;
        private String korean;
        private String partOfSpeech;
        private String meaning;

        public Word toEntity() {
            return new Word(id, essayId, korean, partOfSpeech, meaning);
        }
    }
}

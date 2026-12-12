package com.example.sseobom.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

// 엔티티 2개
public class EssayEntity {

    // 내 답안)
    @Entity(name = "Essay")
    @Table(name = "essay")
    @NoArgsConstructor
    @AllArgsConstructor
    @Getter
    @ToString
    public static class Essay {
        public static final int MIN_CHARS = 600;
        public static final int MAX_CHARS = 700;

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column
        private String title;

        @Column
        private String topic;

        @Column(length = 2000)
        private String question;

        @Column(length = 4000)
        private String content;

        public int getCharCount() {
            if (content == null) {
                return 0;
            }
            return content.replaceAll("\\R", "").length();
        }


        public boolean isInRange() {
            int n = getCharCount();
            return n >= MIN_CHARS && n <= MAX_CHARS;
        }

        public boolean isTooShort() {
            return getCharCount() < MIN_CHARS;
        }
    }


    @Entity(name = "Word")
    @Table(name = "essay_word")
    @NoArgsConstructor
    @AllArgsConstructor
    @Getter
    @ToString
    public static class Word {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column
        private Long essayId;

        @Column
        private String korean;

        @Column
        private String partOfSpeech;

        @Column
        private String meaning;
    }
}

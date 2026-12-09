package com.flashcard.english_card.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
public class ReviewRecordDTO {
    private Long id;
    private Long flashcardId;
    private String rating; //đánh giá
    private LocalDateTime reviewedAt;
}


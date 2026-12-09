package com.flashcard.english_card.controller;

import com.flashcard.english_card.dto.response.ReviewRecordDTO;
import com.flashcard.english_card.service.ReviewRecordService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewRecordController {
    private final ReviewRecordService reviewRecordService;

    public ReviewRecordController(ReviewRecordService reviewRecordService){
        this.reviewRecordService = reviewRecordService;
    }

    //lấy toàn bộ lịch sử ôn tập
    @GetMapping("/me")
    public ResponseEntity<List<ReviewRecordDTO>> getMyReviewHistory(Authentication authentication){
        return ResponseEntity.ok(reviewRecordService.getMyReviewHistory(authentication.getName()));
    }
    /// [
    ///{
    ///     "id": 1,
    ///     "flashcardId": 5,
    ///     "rating": "INCORRECT",
    ///     "reviewedAt": "2026-12-09T13:40:10"
    ///   },
    ///   {
    ///     "id": 2,
    ///     "flashcardId": 8,
    ///     "rating": "CORRECT",
    ///     "reviewedAt": "2026-12-09T13:41:05"
    ///   },
    ///   {
    ///     "id": 3,
    ///     "flashcardId": 5,
    ///     "rating": "CORRECT",
    ///     "reviewedAt": "2026-12-09T13:45:22"
    ///   }
    /// ]

    //lấy lịch sử ôn tập của flashcard
    @GetMapping("/flashcard/{flashcardId}")
    public ResponseEntity<List<ReviewRecordDTO>> getReviewHistoryByFlashcard(
            @PathVariable Long flashcardId,
            Authentication authentication){
        return ResponseEntity.ok(reviewRecordService.getReviewHistoryByFlashcard(flashcardId, authentication.getName()));
    }
    /// [
    ///{
    ///     "id": 1,
    ///     "flashcardId": 5,
    ///     "rating": "INCORRECT",
    ///     "reviewedAt": "2026-12-09T13:40:10"
    ///   },
    ///   {
    ///     "id": 3,
    ///     "flashcardId": 5,
    ///     "rating": "CORRECT",
    ///     "reviewedAt": "2026-12-09T13:45:22"
    ///   }
    /// ]

}


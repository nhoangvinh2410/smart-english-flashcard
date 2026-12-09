package com.flashcard.english_card.repository;

import com.flashcard.english_card.entity.ReviewRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRecordRepository extends JpaRepository<ReviewRecord, Long> {
    //xem nhật ký ôn tập của 1 user và sắp xếp lên đầu
    List<ReviewRecord> findByUserIdOrderByReviewedAtDesc(Long id);
    //xem nhật ký ôn tập của 1 flashcard cụ thể của user
    List<ReviewRecord> findByFlashcardIdAndUserId(Long flashcardId, Long userId);
}

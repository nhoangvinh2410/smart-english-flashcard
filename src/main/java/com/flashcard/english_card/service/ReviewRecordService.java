package com.flashcard.english_card.service;

import com.flashcard.english_card.dto.response.ReviewRecordDTO;
import com.flashcard.english_card.entity.Flashcard;
import com.flashcard.english_card.entity.User;

import java.util.List;

public interface ReviewRecordService {
    // Hàm nội bộ để FlashcardService gọi ngầm mỗi khi user lật thẻ
    void recordReview(User user, Flashcard flashcard, String rating);
    // Lấy toàn bộ nhật ký ôn tập của user đang đăng nhập
    List<ReviewRecordDTO> getMyReviewHistory(String username);
    // Lấy nhật ký ôn tập của 1 flashcard cụ thể (ví dụ: từ hay sai)
    List<ReviewRecordDTO> getReviewHistoryByFlashcard(Long flashcardId, String username);
}
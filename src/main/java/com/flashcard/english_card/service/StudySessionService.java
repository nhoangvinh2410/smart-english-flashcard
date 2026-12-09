package com.flashcard.english_card.service;

import com.flashcard.english_card.dto.response.StudySessionDTO;

import java.util.List;

public interface StudySessionService {
    //bắt đầu phiên học
    StudySessionDTO startSession(String username);
    //kết thúc phiên học
    StudySessionDTO endSession(String username);
    //lịch sử các phiên đã học
    List<StudySessionDTO> getMySesion(String username);
    //tự động đếm thẻ đã ôn (chạy ngầm nội bộ gọi từ flashcardserviceimpl)
    void incrementReviewedCount(Long userId);
}

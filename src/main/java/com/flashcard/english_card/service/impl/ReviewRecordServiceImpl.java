package com.flashcard.english_card.service.impl;

import com.flashcard.english_card.dto.response.ReviewRecordDTO;
import com.flashcard.english_card.entity.Flashcard;
import com.flashcard.english_card.entity.ReviewRecord;
import com.flashcard.english_card.entity.User;
import com.flashcard.english_card.repository.ReviewRecordRepository;
import com.flashcard.english_card.repository.UserRepository;
import com.flashcard.english_card.service.ReviewRecordService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReviewRecordServiceImpl implements ReviewRecordService {
    private final ReviewRecordRepository reviewRecordRepository;
    private final UserRepository userRepository;

    public ReviewRecordServiceImpl(
            ReviewRecordRepository reviewRecordRepository,
            UserRepository userRepository){
        this.reviewRecordRepository = reviewRecordRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    // Hàm nội bộ để FlashcardService gọi ngầm mỗi khi user lật thẻ
    public void recordReview(User user, Flashcard flashcard, String rating){
        ReviewRecord record = new ReviewRecord();
        record.setUser(user);
        record.setFlashcard(flashcard);
        record.setRating(rating);
        record.setReviewedAt(LocalDateTime.now());
        reviewRecordRepository.save(record);
    }

    @Override
    @Transactional(readOnly = true)
    // Lấy toàn bộ nhật ký ôn tập của user đang đăng nhập
    public List<ReviewRecordDTO> getMyReviewHistory(String username){
        User user = userRepository.findByUsername(username)
                .orElseThrow(()-> new RuntimeException("Không tìm thấy người dùng: " +username));
        return reviewRecordRepository.findByUserIdOrderByReviewedAtDesc(user.getId())
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    // Lấy nhật ký ôn tập của 1 flashcard cụ thể
    public List<ReviewRecordDTO> getReviewHistoryByFlashcard(Long flashcardId, String username){
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng " +username));
        return reviewRecordRepository.findByFlashcardIdAndUserId(flashcardId, user.getId())
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private ReviewRecordDTO toDTO(ReviewRecord record){
        return ReviewRecordDTO.builder()
                .id(record.getId())
                .flashcardId(record.getFlashcard().getId())
                .rating(record.getRating())
                .reviewedAt(record.getReviewedAt())
                .build();
    }
}
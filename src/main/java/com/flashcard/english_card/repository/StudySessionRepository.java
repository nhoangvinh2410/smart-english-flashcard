package com.flashcard.english_card.repository;

import com.flashcard.english_card.entity.StudySession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudySessionRepository extends JpaRepository<StudySession, Long> {
    // Lấy toàn bộ lịch sử phiên học của user (mới nhất xếp lên đầu)
    List<StudySession> findByUserIdOrderByStartTimeDesc(Long userId);
    // Tìm phiên học đang mở (chưa có endTime) chưa có thời gian kết thúc của user
    Optional<StudySession> findFirstByUserIdAndEndTimeIsNullOrderByStartTimeDesc(Long userId);
}
//người dùng bấm bắt đầu phiên học
//kiểm tra xem trước đó user có lỡ mở phiên học nào chưa bấm kết thúc hok?
//nếu chưa có thời gian kết thúc (endTime đang null), thì tự động kết thúc cũ trước khi mở cái mới
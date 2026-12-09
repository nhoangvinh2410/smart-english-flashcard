package com.flashcard.english_card.service.impl;

import com.flashcard.english_card.dto.response.StudySessionDTO;
import com.flashcard.english_card.entity.StudySession;
import com.flashcard.english_card.entity.User;
import com.flashcard.english_card.repository.StudySessionRepository;
import com.flashcard.english_card.repository.UserRepository;
import com.flashcard.english_card.service.StudySessionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudySessionServiceImpl implements StudySessionService {
    private final StudySessionRepository studySessionRepository;
    private final UserRepository userRepository;

    public StudySessionServiceImpl(
            StudySessionRepository studySessionRepository,
            UserRepository userRepository){
        this.studySessionRepository = studySessionRepository;
        this.userRepository = userRepository;
    }

///    // Lấy toàn bộ lịch sử phiên học của user (mới nhất xếp lên đầu)
//    List<StudySession> findByUserIdOrderByStartTimeDesc(Long userId);
///    // Tìm phiên học đang mở (chưa có endTime) chưa có thời gian kết thúc của user
//    Optional<StudySession> findFirstByUserIdAndEndTimeIsNullOrderByStartTimeDesc(Long userId);

    private User getCurrentUser(String username){
        return userRepository.findByUsername(username)
                .orElseThrow(()-> new RuntimeException("Không tìm thấy người dùng " +username));
    }

    //người dùng bấm bắt đầu phiên học
    //kiểm tra xem trước đó user có lỡ mở phiên học nào chưa bấm kết thúc hok?
    //nếu chưa có thời gian kết thúc (endTime đang null), thì tự động kết thúc cũ trước khi mở cái mới
    @Override
    @Transactional
    public StudySessionDTO startSession(String username){
        User user = getCurrentUser(username);
        studySessionRepository.findFirstByUserIdAndEndTimeIsNullOrderByStartTimeDesc(user.getId())
                .ifPresent(oldSession -> {
                    oldSession.setEndTime(LocalDateTime.now());
                    studySessionRepository.save(oldSession);
                });
        //tạo 1 phiếu học mới
        StudySession studySession = new StudySession();
        studySession.setUser(user);
        studySession.setStartTime(LocalDateTime.now());
        studySession.setTotalCardsReviewed(0);

        return toDTO(studySessionRepository.save(studySession));
    }

    @Override
    @Transactional
    //người dùng bấm kết thúc phiên học hoặc hết thẻ, thoát (phiên học đang mở)
    //nếu người bấm kết thúc thêm phát nữa m ko có phiên học thì nó sẽ thông báo "Không..ra"
    public StudySessionDTO endSession(String username){
        User user = getCurrentUser(username);
        StudySession studySession = studySessionRepository
                .findFirstByUserIdAndEndTimeIsNullOrderByStartTimeDesc(user.getId())
                .orElseThrow(()-> new RuntimeException("Không tìm thấy phiên học nào đang diễn ra"));
        studySession.setEndTime(LocalDateTime.now());
        return toDTO(studySessionRepository.save(studySession));
    }

    @Override
    @Transactional(readOnly = true)
    //lịch sử các phiên đã học
    public List<StudySessionDTO> getMySesion(String username){
        User user = getCurrentUser(username);
        return studySessionRepository.findByUserIdOrderByStartTimeDesc(user.getId())
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    //tự động đếm thẻ đã ôn (chạy ngầm nội bộ gọi từ flashcardserviceimpl)
    public void incrementReviewedCount(Long userId){
        studySessionRepository.findFirstByUserIdAndEndTimeIsNullOrderByStartTimeDesc(userId)
                .ifPresent(studySession -> {
                    studySession.setTotalCardsReviewed(studySession.getTotalCardsReviewed() + 1);
                    studySessionRepository.save(studySession);
                });
    }


    private StudySessionDTO toDTO(StudySession studySession){
        return StudySessionDTO.builder()
                .id(studySession.getId())
                .startTime(studySession.getStartTime())
                .endTime(studySession.getEndTime())
                .totalCardsReviewed(studySession.getTotalCardsReviewed())
                .build();
    }

}

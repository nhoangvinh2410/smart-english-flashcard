package com.flashcard.english_card.controller;

import com.flashcard.english_card.dto.response.StudySessionDTO;
import com.flashcard.english_card.service.StudySessionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/study-sessions")
public class StudySessionController {
    private final StudySessionService studySessionService;

    public StudySessionController(StudySessionService studySessionService) {
        this.studySessionService = studySessionService;
    }

    //bắt đầu phiên học
    @PostMapping("/start")
    public ResponseEntity<StudySessionDTO> startSession(Authentication authentication) {
        return ResponseEntity.ok(studySessionService.startSession(authentication.getName()));
    }
    /// {
    ///   "id": 2,
    ///   "startTime": "2026-12-09T20:30:00",
    ///   "endTime": null,
    ///   "totalCardsReviewed": 0
    /// }

    //kết thúc phiên học
    @PostMapping("/end")
    public ResponseEntity<StudySessionDTO> endSession(Authentication authentication) {
        return ResponseEntity.ok(studySessionService.endSession(authentication.getName()));
    }
    /// {
    ///   "id": 2,
    ///   "startTime": "2026-12-09T20:30:00",
    ///   "endTime": "2026-12-09T20:42:15",
    ///   "totalCardsReviewed": 8
    /// }

    //lịch sử các phiên đã học
    @GetMapping("/me")
    public ResponseEntity<List<StudySessionDTO>> getMySession(Authentication authentication) {
        return ResponseEntity.ok(studySessionService.getMySesion(authentication.getName()));
    }
    /// [
    ///{
    ///     "id": 1,
    ///     "startTime": "2026-12-09T08:00:00",
    ///     "endTime": "2026-12-09T08:15:30",
    ///     "totalCardsReviewed": 12
    ///   },
    ///   {
    ///     "id": 2,
    ///     "startTime": "2026-12-09T20:30:00",
    ///     "endTime": "2026-12-09T20:42:15",
    ///     "totalCardsReviewed": 8
    ///   }
    /// ]

}


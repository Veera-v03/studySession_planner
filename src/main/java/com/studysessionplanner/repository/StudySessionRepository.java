package com.studysessionplanner.repository;

import com.studysessionplanner.model.StudySession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface StudySessionRepository extends JpaRepository<StudySession, Long> {
    List<StudySession> findByUserUserId(Long userId);
    List<StudySession> findByCourseCourseId(Long courseId);
    List<StudySession> findBySessionDate(LocalDate sessionDate);
}
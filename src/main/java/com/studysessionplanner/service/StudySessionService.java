package com.studysessionplanner.service;

import com.studysessionplanner.model.Course;
import com.studysessionplanner.model.StudySession;
import com.studysessionplanner.model.User;
import com.studysessionplanner.repository.CourseRepository;
import com.studysessionplanner.repository.StudySessionRepository;
import com.studysessionplanner.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudySessionService {
    private final StudySessionRepository studySessionRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public List<StudySession> getAllStudySessions() {
        return studySessionRepository.findAll();
    }

    public Optional<StudySession> getStudySessionById(Long id) {
        return studySessionRepository.findById(id);
    }

    public StudySession createStudySession(StudySession session, Long userId, Long courseId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));

        session.setUser(user);
        session.setCourse(course);

        return studySessionRepository.save(session);
    }

    public StudySession updateStudySession(Long id, StudySession sessionDetails) {
        StudySession session = studySessionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Study session not found with id: " + id));

        session.setTitle(sessionDetails.getTitle());
        session.setDescription(sessionDetails.getDescription());
        session.setSessionDate(sessionDetails.getSessionDate());
        session.setStartTime(sessionDetails.getStartTime());
        session.setDurationMin(sessionDetails.getDurationMin());
        session.setStatus(sessionDetails.getStatus());

        return studySessionRepository.save(session);
    }

    public void deleteStudySession(Long id) {
        StudySession session = studySessionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Study session not found with id: " + id));
        studySessionRepository.delete(session);
    }

    public List<StudySession> getStudySessionsByUserId(Long userId) {
        return studySessionRepository.findByUserUserId(userId);
    }

    public List<StudySession> getStudySessionsByCourseId(Long courseId) {
        return studySessionRepository.findByCourseCourseId(courseId);
    }

    public List<StudySession> getStudySessionsByDate(LocalDate date) {
        return studySessionRepository.findBySessionDate(date);
    }
}
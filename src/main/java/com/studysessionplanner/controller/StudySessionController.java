package com.studysessionplanner.controller;

import com.studysessionplanner.model.Course;
import com.studysessionplanner.model.StudySession;
import com.studysessionplanner.model.User;
import com.studysessionplanner.service.CourseService;
import com.studysessionplanner.service.StudySessionService;
import com.studysessionplanner.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/study-sessions")
@RequiredArgsConstructor
public class StudySessionController {
    private final StudySessionService studySessionService;
    private final UserService userService;
    private final CourseService courseService;

    @GetMapping
    public String getAllStudySessions(Model model) {
        try {
            List<StudySession> sessions = studySessionService.getAllStudySessions();
            List<User> users = userService.getAllUsers();
            List<Course> courses = courseService.getAllCourses();

            model.addAttribute("sessions", sessions);
            model.addAttribute("users", users);
            model.addAttribute("courses", courses);

            return "study-sessions";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading study sessions: " + e.getMessage());
            return "study-sessions";
        }
    }

    @PostMapping
    public String createStudySession(@RequestParam Long userId,
                                     @RequestParam Long courseId,
                                     @RequestParam String title,
                                     @RequestParam(required = false) String description,
                                     @RequestParam LocalDate sessionDate,
                                     @RequestParam String startTime,
                                     @RequestParam Integer durationMin,
                                     @RequestParam(defaultValue = "PLANNED") StudySession.SessionStatus status,
                                     Model model) {
        try {
            StudySession studySession = StudySession.builder()
                    .title(title)
                    .description(description)
                    .sessionDate(sessionDate)
                    .startTime(java.time.LocalTime.parse(startTime))
                    .durationMin(durationMin)
                    .status(status)
                    .build();

            studySessionService.createStudySession(studySession, userId, courseId);
            return "redirect:/study-sessions";
        } catch (Exception e) {
            model.addAttribute("error", "Error creating study session: " + e.getMessage());
            return getAllStudySessions(model);
        }
    }

    @PostMapping("/{id}/delete")
    public String deleteStudySession(@PathVariable Long id) {
        studySessionService.deleteStudySession(id);
        return "redirect:/study-sessions";
    }

    @PostMapping("/{id}/update-status")
    public String updateSessionStatus(@PathVariable Long id,
                                      @RequestParam StudySession.SessionStatus status) {
        StudySession studySession = studySessionService.getStudySessionById(id)
                .orElseThrow(() -> new RuntimeException("Session not found"));
        studySession.setStatus(status);
        studySessionService.updateStudySession(id, studySession);
        return "redirect:/study-sessions";
    }
}
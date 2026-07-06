package com.studysessionplanner.controller;

import com.studysessionplanner.model.Course;
import com.studysessionplanner.model.User;
import com.studysessionplanner.service.CourseService;
import com.studysessionplanner.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;
    private final UserService userService;

    @GetMapping
    public String getAllCourses(Model model) {
        try {
            List<Course> courses = courseService.getAllCourses();
            List<User> users = userService.getAllUsers();

            model.addAttribute("courses", courses);
            model.addAttribute("users", users);
            return "courses";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading courses: " + e.getMessage());
            return "courses";
        }
    }

    @PostMapping
    public String createCourse(@RequestParam String name,
                               @RequestParam(required = false) String description,
                               @RequestParam Long userId,
                               Model model) {
        try {
            Course course = Course.builder()
                    .name(name)
                    .description(description)
                    .build();

            courseService.createCourseForUser(course, userId);
            return "redirect:/courses";
        } catch (Exception e) {
            model.addAttribute("error", "Error creating course: " + e.getMessage());
            return getAllCourses(model);
        }
    }

    @PostMapping("/{id}/delete")
    public String deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return "redirect:/courses";
    }
}
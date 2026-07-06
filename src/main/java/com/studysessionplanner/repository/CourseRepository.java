package com.studysessionplanner.repository;

import com.studysessionplanner.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByUserUserId(Long userId);
    List<Course> findByNameContainingIgnoreCase(String name);
}
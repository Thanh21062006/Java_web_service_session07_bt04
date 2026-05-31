package com.bank.digital.transaction.bai4;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/{id}")
    public String getCourse(@PathVariable Long id) {

        return courseService.findCourseById(id);
    }
}

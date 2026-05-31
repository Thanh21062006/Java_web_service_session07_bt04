package com.bank.digital.transaction.bai4;

import org.springframework.stereotype.Service;

@Service
public class CourseService {

    public String findCourseById(Long id) {

        throw new ResourceNotFoundException(
                "Không tìm thấy khóa học với id = " + id
        );
    }
}

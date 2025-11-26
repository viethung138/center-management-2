package com.example.center_management.service;

import java.util.List;

import com.example.center_management.dto.request.CourseCreateRequest;
import com.example.center_management.dto.request.CourseUpdateRequest;
import com.example.center_management.dto.response.CourseResponse;
import org.springframework.data.domain.Page;

public interface CourseService {

    CourseResponse create(CourseCreateRequest request);

    CourseResponse getById(Long id);

    CourseResponse update(Long id, CourseUpdateRequest request);

    void delete(Long id);

    // CHANGED: thêm tham số String status để lọc theo trạng thái thời gian (UPCOMING/ONGOING/COMPLETED)
    Page<CourseResponse> getAll(String status, int page, int size);
}

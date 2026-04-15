package com.sovanroth.porfolio.feature.workinfo.controller;

import com.sovanroth.porfolio.base.ApiResponse;
import com.sovanroth.porfolio.feature.workinfo.service.WorkService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/app")
class WorkController {

    private final WorkService workService;

    public WorkController(WorkService workService) {
        this.workService = workService;
    }

    @GetMapping("/all-works")
    public ApiResponse<Map<String, Object>> getAllWorks() throws Exception {
        return workService.getAllWorkPlace();
    }

}
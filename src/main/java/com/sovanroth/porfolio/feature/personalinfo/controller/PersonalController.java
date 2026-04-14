package com.sovanroth.porfolio.feature.personalinfo.controller;

import com.sovanroth.porfolio.base.ApiResponse;
import com.sovanroth.porfolio.feature.personalinfo.entity.InfoEntity;
import com.sovanroth.porfolio.feature.personalinfo.services.InfoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Locale;
import java.util.Map;

@RestController
@RequestMapping("/api/app")
public class PersonalController {

    private final InfoService infoService;

    public PersonalController (InfoService infoService) {
        this.infoService = infoService;
    }

    @GetMapping("/all-personal-info")
    public ApiResponse<Map<String, Object>> getAllUserInfo() throws Exception {
        return infoService.getAllUserInfo();
    }

    @GetMapping("/all-personal-info/{id}")
    public ApiResponse<Map<String, Object>> getAllUserInfoById(@PathVariable String id) throws Exception {
        return infoService.getAllUserInfoById(id);
    }

}

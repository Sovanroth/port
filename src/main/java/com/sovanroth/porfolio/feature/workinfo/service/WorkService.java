package com.sovanroth.porfolio.feature.workinfo.service;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.sovanroth.porfolio.base.ApiResponse;

@Service
public interface WorkService {

    ApiResponse<Map<String, Object>> getAllWorkPlace() throws Exception;

    ApiResponse<Map<String, Object>> getAllDetailWorkPlace() throws Exception;

    ApiResponse<Map<String, Object>> getLangCode() throws Exception;

}

package com.sovanroth.porfolio.feature.personalinfo.services;

import com.sovanroth.porfolio.base.ApiResponse;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public interface InfoService {

    ApiResponse<Map<String, Object>> getAllUserInfo() throws Exception;
    ApiResponse<Map<String, Object>> getAllUserInfoById(String id) throws Exception;
}

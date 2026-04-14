package com.sovanroth.porfolio.feature.personalinfo.services;

import com.sovanroth.porfolio.base.ApiResponse;
import com.sovanroth.porfolio.feature.personalinfo.dao.InfoDao;
import com.sovanroth.porfolio.feature.personalinfo.dtos.InfoResponse.InfoResponse;
import com.sovanroth.porfolio.feature.personalinfo.entity.InfoEntity;
import com.sovanroth.porfolio.feature.personalinfo.projection.InfoResponseProjection;
import com.sovanroth.porfolio.util.AppGlobalUtil;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class InfoServiceImp implements InfoService {

    private final InfoDao infoDao;

    public InfoServiceImp(InfoDao infoDao) {
        this.infoDao = infoDao;
    }

    @Override
    public ApiResponse<Map<String, Object>> getAllUserInfo() throws Exception {
        var responseFromDB = infoDao.getAllUserInfo();

        if (responseFromDB == null || responseFromDB.isEmpty()) {
            return ApiResponse.error("Cannot get info of all user");
        }

        var response = responseFromDB.stream()
                .map(info -> new InfoResponse(
                        info.getAddress(),
                        AppGlobalUtil.formatDateDDMMMYYYY(info.getDateOfBirth()),
                        info.getFirstName(),
                        info.getLastName()
                ))
                .toList();

        return ApiResponse.success(
                "success",
                Map.of("userList", response)
        );
    }

    @Override
    public ApiResponse<Map<String, Object>> getAllUserInfoById(String id) throws Exception {

        var responseFromDb = infoDao.getUserInfoById(id);

        if (responseFromDb == null || responseFromDb.isEmpty()) {
            return ApiResponse.error("Cannot found info with user id " + id);
        }

        var response = responseFromDb.stream()
                .map(info -> new InfoResponse(
                        info.getAddress(),
                        AppGlobalUtil.formatDateDDMMMYYYY(info.getDateOfBirth()),
                        info.getFirstName(),
                        info.getLastName()
                ))
                .toList();

        return ApiResponse.success("success",
                Map.of("userList", response));
    }
}

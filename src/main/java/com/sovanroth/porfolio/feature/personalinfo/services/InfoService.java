package com.sovanroth.porfolio.feature.personalinfo.services;

import com.sovanroth.porfolio.feature.personalinfo.dtos.InfoResponse.InfoResponse;
import com.sovanroth.porfolio.feature.personalinfo.entity.InfoEntity;
import com.sovanroth.porfolio.feature.personalinfo.projection.InfoResponseProjection;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface InfoService {

    List<InfoResponse> getAllUserInfo() throws Exception;
}

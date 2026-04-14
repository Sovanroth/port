package com.sovanroth.porfolio.feature.personalinfo.services;

import com.sovanroth.porfolio.feature.personalinfo.dao.InfoDao;
import com.sovanroth.porfolio.feature.personalinfo.dtos.InfoResponse.InfoResponse;
import com.sovanroth.porfolio.feature.personalinfo.entity.InfoEntity;
import com.sovanroth.porfolio.feature.personalinfo.projection.InfoResponseProjection;
import com.sovanroth.porfolio.util.AppGlobalUtil;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class InfoServiceImp implements InfoService {

    private final InfoDao infoDao;

    public InfoServiceImp (InfoDao infoDao) {
        this.infoDao = infoDao;
    }

    @Override
    public List<InfoResponse> getAllUserInfo() throws Exception {

        try {
            var responseFromDB = infoDao.getAllUserInfo();

            if (responseFromDB.isEmpty()) throw new Exception("Get empty from DB");

            // FORMAT DATE
            var response = new ArrayList<InfoResponse>();

            for (var eachInfo : responseFromDB) {
                response.add(
                        new InfoResponse(
                                eachInfo.getAddress(),
                                AppGlobalUtil.formatDate(eachInfo.getDateOfBirth()),
                                eachInfo.getFirstName(),
                                eachInfo.getLastName()
                        )
                );
            }


            return response;
        } catch (Exception e) {
            throw e;
        }
    }
}

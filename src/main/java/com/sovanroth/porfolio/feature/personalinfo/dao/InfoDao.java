package com.sovanroth.porfolio.feature.personalinfo.dao;

import com.sovanroth.porfolio.feature.personalinfo.entity.InfoEntity;
import com.sovanroth.porfolio.feature.personalinfo.projection.InfoResponseProjection;
import com.sovanroth.porfolio.feature.personalinfo.repository.InfoRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Component
public class InfoDao {

    private final InfoRepository repository;

    public InfoDao(InfoRepository repository) {
        this.repository = repository;
    }

    public List<InfoResponseProjection> getAllUserInfo() throws Exception {
        return repository.findAllInfo();
    }

    public List<InfoResponseProjection> getUserInfoById(String id) throws Exception {

        return repository.findUserById(id);
    }


}

package com.sovanroth.porfolio.feature.workinfo.dao;

import java.util.List;

import org.springframework.stereotype.Component;

import com.sovanroth.porfolio.feature.workinfo.entity.WorkEntity;
import com.sovanroth.porfolio.feature.workinfo.repository.WorkRepository;

@Component
public class WorkDao {

    private final WorkRepository repostiory;

    public WorkDao(WorkRepository repostiory) {
        this.repostiory = repostiory;
    }

    public List<WorkEntity> getAllWorkInfo() throws Exception {
        return repostiory.findAllByOrderByStartDateDesc();
    }

}

package com.sovanroth.porfolio.feature.workinfo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sovanroth.porfolio.feature.workinfo.entity.WorkEntity;

public interface WorkRepository extends JpaRepository<WorkEntity, Integer> {

    List<WorkEntity> findAllByOrderByStartDateDesc();

}

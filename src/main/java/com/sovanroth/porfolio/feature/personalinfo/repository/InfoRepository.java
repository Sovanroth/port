package com.sovanroth.porfolio.feature.personalinfo.repository;

import com.sovanroth.porfolio.feature.personalinfo.entity.InfoEntity;
import com.sovanroth.porfolio.feature.personalinfo.projection.InfoResponseProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface InfoRepository extends JpaRepository<InfoEntity, Integer> {

    @Query("""
                SELECT i.firstName AS firstName,
                       i.lastName AS lastName,
                       i.dateOfBirth AS dateOfBirth,
                       i.address AS address
                FROM InfoEntity i
            """)
    List<InfoResponseProjection> findAllInfo();

    @Query("""
                SELECT i.firstName AS firstName,
                       i.lastName AS lastName,
                       i.dateOfBirth AS dateOfBirth,
                       i.address AS address
                FROM InfoEntity i WHERE i.id = :id
            """)
    List<InfoResponseProjection> findUserById(String id);
}

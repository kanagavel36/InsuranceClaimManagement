package com.insuranceclaimmanagement.main.dao;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.insuranceclaimmanagement.main.entity.MasterCityEntity;

@Repository
public interface IMasterCityDAO extends JpaRepository<MasterCityEntity, Integer> {
    List<MasterCityEntity> findByState_StateId(Integer stateId);
}
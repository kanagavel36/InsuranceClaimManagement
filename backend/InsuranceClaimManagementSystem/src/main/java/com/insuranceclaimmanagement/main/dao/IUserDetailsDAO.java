package com.insuranceclaimmanagement.main.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.insuranceclaimmanagement.main.entity.UserDetailsEntity;

@Repository
public interface IUserDetailsDAO extends JpaRepository<UserDetailsEntity, Integer> {
}
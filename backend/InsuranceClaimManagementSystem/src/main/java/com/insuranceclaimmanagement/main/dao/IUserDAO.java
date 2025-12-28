package com.insuranceclaimmanagement.main.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.insuranceclaimmanagement.main.entity.UsersEntity;

@Repository
public interface IUserDAO extends JpaRepository<UsersEntity, Integer> {

	@Query("SELECT u FROM UsersEntity u LEFT JOIN FETCH u.userDetails WHERE u.userId = :userId")
	Optional<UsersEntity> findByIdWithUserDetails(@Param("userId") Integer userId);

	@Query("SELECT u FROM UsersEntity u LEFT JOIN FETCH u.userDetails")
	List<UsersEntity> findAllWithUserDetails();

	@Query("SELECT u FROM UsersEntity u LEFT JOIN FETCH u.userDetails WHERE u.userEmail = :userEmail")
	Optional<UsersEntity> findByUserEmail(@Param("userEmail") String userEmail);
	
	Optional<UsersEntity> findByUserDetails_MobileNumber(String mobile);
	Optional<UsersEntity> findByUserDetails_PanNumber(String pan);
	Optional<UsersEntity> findByUserDetails_AadhaarNumber(String aadhaar);
	Optional<UsersEntity> findByUserDetails_BankAccountNumber(String bankAccount);
}
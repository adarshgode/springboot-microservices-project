package com.userservice.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.userservice.demo.entity.User;

@Repository
public interface UserRespository extends JpaRepository<User, Long>{
 
}

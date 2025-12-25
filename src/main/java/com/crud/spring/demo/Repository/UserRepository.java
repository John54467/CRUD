package com.crud.spring.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crud.spring.demo.Entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity,Long> {

}

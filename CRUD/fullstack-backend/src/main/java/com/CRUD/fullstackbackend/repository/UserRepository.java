package com.CRUD.fullstackbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.CRUD.fullstackbackend.model.User;

public interface UserRepository extends JpaRepository<User,Long> {
}

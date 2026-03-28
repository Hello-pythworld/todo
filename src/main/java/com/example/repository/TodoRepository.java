package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.TodoEntity;

public interface TodoRepository extends JpaRepository<TodoEntity, Long> {
	List<TodoEntity> findByUser_Username(String username);
}
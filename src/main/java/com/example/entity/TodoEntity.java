package com.example.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

@Entity
public class TodoEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String title;
	private String description;
	private boolean isCompleted;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	
	@PrePersist
	public void prePersist() {
		this.createdAt = LocalDateTime.now();
		this.updatedAt = LocalDateTime.now();
	}
	@PreUpdate
	public void preUpdate() {
		this.updatedAt = LocalDateTime.now();
	}
	//Getter & Setter
	public Long getId() { return id; }
	public void setId(Long id) {this.id = id; }
	
	public String getTitle() { return title; }
	public void setTitle(String title) {this.title = title;}
	
	public String getDescription() {return description; }
	public void setDescription(String description) {this.description = description; }
	
	public boolean isCompleted() { return isCompleted; }
	public void setCompleted(boolean completed) {isCompleted = completed; }
	
	public LocalDateTime getCreatedAt() { return createdAt; }
	public LocalDateTime getUpdatedAt() { return updatedAt; }
	
	}


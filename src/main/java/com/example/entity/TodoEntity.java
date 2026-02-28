package com.example.entity;

import java.time.LocalDateTime;

public class TodoEntity {
	private Long id;
	private String title;
	private String description;
	private boolean isCompleted;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
}

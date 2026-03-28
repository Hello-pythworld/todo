package com.example.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TodoResponseDTO {

	private Long id;
	private String title;
	private String description; // ✅ 추가
	private boolean completed;
	private LocalDateTime createdAt;

	private String priority;
	private String category;
	private LocalDate dueDate;
	
}
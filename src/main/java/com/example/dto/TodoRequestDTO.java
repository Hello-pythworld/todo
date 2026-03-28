package com.example.dto;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TodoRequestDTO {
	private String title;
	private String description;
	
	private String priority;
	private String category;
	private LocalDate dueDate;
}

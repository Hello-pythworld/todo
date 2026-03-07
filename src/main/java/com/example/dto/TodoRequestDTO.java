package com.example.dto;

public class TodoRequestDTO {
	private String title;
	private String description;
	public String getTitle() {
	    return title;  // 그냥 필드 반환
	}
	public String getDescription() {
	    return description;  // 그냥 필드 반환
	}
	// Setter
	public void setTitle(String title) {
		this.title = title;
	}
	public void setDescription(String description) {
		this.description = description;
	}
}

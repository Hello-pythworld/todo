package com.example.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.TodoRequestDTO;
import com.example.dto.TodoResponseDTO;
import com.example.service.TodoService;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

	private final TodoService todoService;

	public TodoController(TodoService todoService) {
		this.todoService = todoService;
	}
	@GetMapping
	public ResponseEntity<List<TodoResponseDTO>> getAllTodos() {
		return ResponseEntity.ok(todoService.getAllTodos());
	}
	// 단건 조회
	@GetMapping("/{id}")
	public ResponseEntity<TodoResponseDTO> getTodoById(@PathVariable Long id) {
		return ResponseEntity.ok(todoService.getTodoById(id));
	}
	// 생성
	@PostMapping
	public ResponseEntity<TodoResponseDTO> createTodo(@RequestBody TodoRequestDTO request) {
		return ResponseEntity.ok(todoService.createTodo(request));
	}

	// 완료 토글
	@PatchMapping("/{id}/toggle")
	public ResponseEntity<TodoResponseDTO> toggleComplete(@PathVariable Long id) {
		return ResponseEntity.ok(todoService.toggleComplete(id));
	}
	// 삭제
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
		todoService.deleteTodo(id);
		return ResponseEntity.noContent().build();
	}
   
}
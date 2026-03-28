package com.example.service;

import java.util.List;
import java.util.stream.Collectors;
import com.example.entity.UserEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.dto.TodoRequestDTO;
import com.example.dto.TodoResponseDTO;
import com.example.entity.TodoEntity;
import com.example.repository.TodoRepository;
import com.example.repository.UserRepository;

@Service
public class TodoService {

    private final TodoRepository todoRepository;
    private final UserRepository userRepository;

    public TodoService(TodoRepository todoRepository, UserRepository userRepository) {
        this.todoRepository = todoRepository;
        this.userRepository = userRepository;
    }

 // SecurityContextHolder에서 username 꺼내기
    public String getCurrentUsername() {
    	return SecurityContextHolder.getContext()
        .getAuthentication().getName();
    }

    public List<TodoResponseDTO> getAllTodos() {
        String username = getCurrentUsername();
        return todoRepository.findByUser_Username(username)
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public TodoResponseDTO getTodoById(Long id) {
        TodoEntity todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));
        return toResponseDTO(todo);
    }

    public TodoResponseDTO createTodo(TodoRequestDTO request) {
    	String username = getCurrentUsername();
    	UserEntity user = userRepository.findByUsername(username)
    			.orElseThrow(() -> new RuntimeException("User not found")); 
    
        TodoEntity todo = new TodoEntity();
        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());
        todo.setCompleted(false);
        todo.setUser(user);
        todo.setPriority(request.getPriority() != null ? request.getPriority() : "MEDIUM");
        todo.setCategory(request.getCategory() != null ? request.getCategory() : "기타");
        todo.setDueDate(request.getDueDate());
        
        return toResponseDTO(todoRepository.save(todo));
    }

    public TodoResponseDTO toggleComplete(Long id) {
        TodoEntity todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));
        todo.setCompleted(!todo.isCompleted());
        return toResponseDTO(todoRepository.save(todo));
    }

    public void deleteTodo(Long id) {
        todoRepository.deleteById(id);
    }

    private TodoResponseDTO toResponseDTO(TodoEntity todo) {
        TodoResponseDTO dto = new TodoResponseDTO();
        dto.setId(todo.getId());
        dto.setTitle(todo.getTitle());
        dto.setDescription(todo.getDescription());
        dto.setCompleted(todo.isCompleted());
        dto.setCreatedAt(todo.getCreatedAt());
        dto.setPriority(todo.getPriority());
        dto.setCategory(todo.getCategory());
        dto.setDueDate(todo.getDueDate());
        return dto;
    }

    public TodoResponseDTO updateTodo(Long id, TodoRequestDTO request) {
        TodoEntity todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());
        todo.setPriority(request.getPriority());
        todo.setCategory(request.getCategory());
        todo.setDueDate(request.getDueDate());

        return toResponseDTO(todoRepository.save(todo));
    }
}
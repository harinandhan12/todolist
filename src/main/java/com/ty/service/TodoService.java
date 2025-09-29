package com.ty.service;

import com.ty.model.Todo;
import java.util.List;

public interface TodoService {
    Todo createTodo(Todo todo);
    List<Todo> getTodosByUser(Long userId);
    Todo updateTodo(Long id, Todo todo);
    void deleteTodo(Long id);
}

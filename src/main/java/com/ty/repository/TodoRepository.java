package com.ty.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ty.model.Todo;
import java.util.List;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    List<Todo> findByUserId(Long userId);
}

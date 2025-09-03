package com.rohith.project;

import com.rohith.project.models.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

//CRUD
public interface TodoRepository extends JpaRepository<Todo, Long> {

}

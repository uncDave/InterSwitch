package com.interswitchtest.TaskManagement.repositories;

import com.interswitchtest.TaskManagement.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {
    Optional<Task> findByCode(String code);
}

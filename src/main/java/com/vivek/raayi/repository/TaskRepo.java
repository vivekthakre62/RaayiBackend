package com.vivek.raayi.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vivek.raayi.entity.Task;

@Repository
public interface TaskRepo extends JpaRepository<Task, Long> {
      List<Task> findTaskByAssigni(String assigni);
}

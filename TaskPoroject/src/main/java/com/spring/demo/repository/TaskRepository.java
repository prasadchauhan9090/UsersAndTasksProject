package com.spring.demo.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.demo.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

	List<Task> findAllByUsersId(long userid);

}

package com.spring.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.demo.entity.Users;

public interface UsersRepository extends JpaRepository<Users, Long> {

}

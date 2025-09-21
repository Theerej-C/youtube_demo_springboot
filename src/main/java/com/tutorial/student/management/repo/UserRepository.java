package com.tutorial.student.management.repo;

import com.tutorial.student.management.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {}

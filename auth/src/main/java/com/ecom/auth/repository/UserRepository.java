package com.ecom.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ecom.auth.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}

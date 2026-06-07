package com.prototype.archunit_poc.repository;

import com.prototype.archunit_poc.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

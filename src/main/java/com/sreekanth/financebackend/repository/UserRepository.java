package com.sreekanth.financebackend.repository;

import com.sreekanth.financebackend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

// 4 operation done automatically
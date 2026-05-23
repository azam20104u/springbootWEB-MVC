package com.lpu.springbootWEB_MVC.repository;

import com.lpu.springbootWEB_MVC.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserModel, Integer> {
    UserModel findByEmail(String email);
}

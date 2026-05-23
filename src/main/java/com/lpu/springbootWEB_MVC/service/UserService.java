package com.lpu.springbootWEB_MVC.service;

import com.lpu.springbootWEB_MVC.model.UserModel;
import com.lpu.springbootWEB_MVC.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserService {

    @Autowired
    private UserRepository repository;
    public void save(UserModel model) {
        repository.save(model);
    }

    public UserModel loginValidation(UserModel model) {
        UserModel dto =repository.findByEmail(model.getEmail());
        if (dto!=null){
            if (dto.getPassword().equals(model.getPassword())){
                return dto;
            }
        }
        return null;
    }
}

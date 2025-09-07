package com.example.demo.Repo;

import org.springframework.data.repository.CrudRepository;

import com.example.demo.Entity.UserEntity;

public interface UserRepo extends CrudRepository<UserEntity, Long>{

	UserEntity findByName(String customername);

}

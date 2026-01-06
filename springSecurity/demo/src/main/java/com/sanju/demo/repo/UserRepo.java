package com.sanju.demo.repo;


import com.sanju.demo.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface UserRepo extends JpaRepository<Users, Integer> {

    Users findByUsername(String username);

}

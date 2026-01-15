package com.example.project.repository;

import com.example.project.model.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {

    User findFirstByEmailAndPassword(String username, String password);
    User findFirstByEmail(String email);
}

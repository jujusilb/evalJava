package com.example.eval.repository;

import com.example.eval.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Users, Integer> {
    Users findByEmailIgnoreCase(String email);

    Optional<Users> findByEmail(String email);

}

package com.formtiket.formtiket.repository;

import com.formtiket.formtiket.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<Users, String> {

    Optional<Users> findByEmail(String email);

    List<Users> findByRole(String role);

}
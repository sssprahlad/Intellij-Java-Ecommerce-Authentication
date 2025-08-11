package com.Ecommerce.repository;

import com.Ecommerce.entity.Users;
import com.Ecommerce.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {

    Optional<Users> findFirstByEmail(String email);

    Users findByRole(UserRole userRole);

}

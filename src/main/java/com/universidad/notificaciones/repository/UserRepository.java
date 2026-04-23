package com.universidad.notificaciones.repository;

import com.universidad.notificaciones.model.User;
import com.universidad.notificaciones.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByRole(UserRole role);
    User findByEmail(String email);
}

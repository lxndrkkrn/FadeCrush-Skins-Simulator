package org.example.fadecrush.repositories;

import org.example.fadecrush.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

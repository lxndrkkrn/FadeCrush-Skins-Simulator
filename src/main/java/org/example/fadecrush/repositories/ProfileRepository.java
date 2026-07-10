package org.example.fadecrush.repositories;

import org.example.fadecrush.entities.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
}

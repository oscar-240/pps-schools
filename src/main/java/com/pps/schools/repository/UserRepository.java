package com.pps.schools.repository;

import com.pps.schools.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long>{

    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    long countBySchoolIdAndRole(Long schoolId, String role);
}

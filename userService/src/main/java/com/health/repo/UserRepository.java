package com.health.repo;

import com.health.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
      boolean existsByEmail(String email);

    boolean existsByKeyclockId(String userId);

    User findByEmail(String email);


}


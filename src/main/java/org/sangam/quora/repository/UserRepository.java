package org.sangam.quora.repository;

import jakarta.validation.constraints.NotBlank;
import org.sangam.quora.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);
}

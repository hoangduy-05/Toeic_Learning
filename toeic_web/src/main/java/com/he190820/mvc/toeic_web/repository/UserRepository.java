package com.he190820.mvc.toeic_web.repository;

import com.he190820.mvc.toeic_web.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    User getUserByUsernameAndPassword(String username, String password);

    User getUserByUsername(String username);
}

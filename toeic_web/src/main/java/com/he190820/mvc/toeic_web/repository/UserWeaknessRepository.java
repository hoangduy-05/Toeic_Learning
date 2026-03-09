package com.he190820.mvc.toeic_web.repository;

import com.he190820.mvc.toeic_web.model.UserWeakness;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserWeaknessRepository extends JpaRepository<UserWeakness,Long> {
}

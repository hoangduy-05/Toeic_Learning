package com.he190820.mvc.toeic_web.repository;

import com.he190820.mvc.toeic_web.model.Answer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnswerRepository extends JpaRepository<Answer,Long> {
}

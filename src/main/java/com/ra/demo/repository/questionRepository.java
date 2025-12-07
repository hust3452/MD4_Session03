package com.ra.demo.repository;

import com.ra.demo.model.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface questionRepository extends JpaRepository<Question,Long> {
    List<Question> findAllByExam_Id(long examId);
}

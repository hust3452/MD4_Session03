package com.ra.demo.service;

import com.ra.demo.model.DTO.ExamDTO;
import com.ra.demo.model.entity.Exam;
import com.ra.demo.repository.examRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class examService {
    @Autowired
    private examRepository examRepository;

    public Page<Exam> findAll(Pageable pageable,String search) {
        return examRepository.findAllAndSearch(search, pageable);
    }

public Exam save(ExamDTO examDTO) {
        Exam exam = Exam
                .builder()
                .title(examDTO.getTitle())
                .description(examDTO.getDescription())
                .build();
        return examRepository.save(exam);
}

public Exam findById(long id) {
        return examRepository.findById(id).orElse(null);
}
public Exam delete(long id) {
        Exam exam = examRepository.findById(id).orElse(null);
        if (exam != null) {
        examRepository.delete(exam);
        }
        return exam;
}
}

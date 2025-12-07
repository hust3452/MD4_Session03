package com.ra.demo.service;

import com.ra.demo.model.DTO.QuestionDTO;
import com.ra.demo.model.entity.Exam;
import com.ra.demo.model.entity.Question;
import com.ra.demo.repository.questionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class questionService {
    @Autowired
    private examService examService;

    @Autowired
    private questionRepository questionRepository;

    public List<Question> getQuestionByExamId(long examId) {
       return questionRepository.findAllByExam_Id(examId);
    }

    public Question save(long examId,QuestionDTO questionDTO) {
        Exam exam =examService.findById(examId);
        Question question = Question
                .builder()
                .exam(exam)
                .content(questionDTO.getContent())
                .build();
        return questionRepository.save(question);
    }
}

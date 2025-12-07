package com.ra.demo.controller;

import com.ra.demo.model.DTO.QuestionDTO;
import com.ra.demo.model.entity.Exam;
import com.ra.demo.model.entity.Question;
import com.ra.demo.service.examService;
import com.ra.demo.service.questionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/question")
public class questionController {
    @Autowired
    private questionService questionservice;
    @Autowired
    private examService examService;

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable long id, Model model) {
        Exam exam =  examService.findById(id);
        List<Question> questions = questionservice.getQuestionByExamId(id);
        model.addAttribute("exam", exam);
        model.addAttribute("questions", questions);
        model.addAttribute("examId",id);
        return "questionList";
    }

    @GetMapping("/detail/{id}/add")
    public String add(@PathVariable long id, Model model) {
        Exam exam =  examService.findById(id);
        model.addAttribute("exam", exam);
        model.addAttribute("question",new QuestionDTO());
        return "questionAdd";
    }

    @PostMapping("/detail/{id}/add")
    public String add(@PathVariable long id, QuestionDTO questionDTO) {
        Question question =  questionservice.save(id,questionDTO);

        if (question != null) {
            return "redirect:/question/detail/" + id;
        }else {
            return "error";
        }
    }

}

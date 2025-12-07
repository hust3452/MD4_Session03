package com.ra.demo.controller;

import com.ra.demo.model.DTO.ExamDTO;
import com.ra.demo.model.entity.Exam;
import com.ra.demo.service.examService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@Controller
@RequestMapping("/exam")
public class examController {
    @Autowired
    private examService examService;

    @GetMapping
    public String exam(Model model,
                       @RequestParam(name = "page",defaultValue = "1") int page,
                       @RequestParam(name = "size",defaultValue = "5") int size
                        ) {
        Page<Exam> examPage = examService.findAll(PageRequest.of(page,size),"");
        List<Integer> pages =new ArrayList<>();
        for (int i=0;i< examPage.getTotalPages();i++){
            pages.add(i);
        }
        model.addAttribute("pages",pages);
        model.addAttribute("exams",examPage.getContent());
        model.addAttribute("totalPage",pages);
        model.addAttribute("size",size);
        return "exam";

    }

    @PostMapping("/add")
    public String addExam(ExamDTO examDTO) {
    Exam exam = examService.save(examDTO);
    if (exam != null) {
        return "redirect:/exam?page=0";
    }else {
        return "redirect:/error";
    }
    }

    @GetMapping("/delete/{id}")
    public String deleteExam(@PathVariable int id) {
        examService.delete(id);
        return "redirect:/exam?page=0";
    }

}

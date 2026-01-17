package com.dinesh.edtechstudentplatform.controller;
import com.dinesh.edtechstudentplatform.respository.CourseRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CourseController {
    private  final CourseRepository courseRepository;
    public CourseController(CourseRepository courseRepository){
        this.courseRepository=courseRepository;
    }
    @GetMapping("/course")
    public String showCourse(Model model){
        model.addAttribute("course",courseRepository.findAll());
        return "course";
    }
}

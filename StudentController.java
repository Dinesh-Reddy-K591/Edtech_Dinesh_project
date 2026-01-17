package com.dinesh.edtechstudentplatform.controller;
import com.dinesh.edtechstudentplatform.model.Student;
import com.dinesh.edtechstudentplatform.respository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Optional;

@Controller
public class StudentController {
    private final StudentRepository studentRepository;
    public StudentController(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }
    @GetMapping("/register")
    public String register(Model model){
        model.addAttribute("student",new Student());
        return "register";
    }
    @PostMapping("/register")
    public String addStudents(@ModelAttribute Student student) {
        studentRepository.save(student);
        return "redirect:/success";
    }
    @GetMapping("/success")
    public String success(){
        return "success";
    }
    @GetMapping("/login")
    public String loginPage(){
        return "login";
    }
//    @PostMapping("/login")
//    public String loginPage(@RequestParam String email,@RequestParam String password,Model model){
//        Student student=studentRepository.findByEmailAndPassword(email,password).orElse(null);
//        if(student!=null){
//            return "redirect:/dashboard";
//        }
//        else{
//            model.addAttribute("error","Invaild Email or Password");
//        }
//        return "login";
//    }
@PostMapping("/login")
public String loginStudent(@RequestParam String email,
                           @RequestParam String password,
                           Model model) {

    Optional<Student> optionalStudent =
            studentRepository.findByEmailAndPassword(email, password);

    if (optionalStudent.isPresent()) {

        Student student = optionalStudent.get();
        LocalDate today = LocalDate.now();
        if (student.getLastLoginDate() != null &&
                student.getLastLoginDate().plusDays(1).equals(today)) {

            student.setStreak(student.getStreak() + 1);

        } else {
            student.setStreak(1);
        }

        student.setLastLoginDate(today);
        studentRepository.save(student);

        model.addAttribute("student", student);
        return "dashboard";
    }

    model.addAttribute("error", "Invalid Email or Password");
    return "login";
}
    @GetMapping("/dashboard")
    public String dashboard(){
        return "dashboard";
    }
    @GetMapping("/calendar")
    public String calendaerPage(){
        return "calendar";
    }
    }

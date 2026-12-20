package com.example.student_management.controller;

import com.example.student_management.model.Student;
import com.example.student_management.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

@Controller
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/students";
    }

    @GetMapping("/students")
    public String listStudents(@RequestParam(value = "keyword", required = false) String keyword,
                               Model model) {
        model.addAttribute("students", service.getStudents(keyword));
        model.addAttribute("keyword", keyword);
        return "students";
    }

    @GetMapping("/students/new")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student";
    }

//    @PostMapping("/students")
//    public String saveStudent(@ModelAttribute("student") Student student) {
//        service.saveStudent(student);
//        return "redirect:/students";
//    }

@PostMapping("/students")
public String saveStudent(
        @Valid @ModelAttribute("student") Student student,
        BindingResult result,
        Model model) {

    if (result.hasErrors()) {
        return "add-student";
    }

    if (service.studentIdExists(student.getStudentId(), null)) {
        model.addAttribute("error", "This ID already exists");
        return "add-student";
    }

    service.saveStudent(student);
    return "redirect:/students";
}

    @PostMapping("/students/update/{id}")
    public String updateStudent(
            @PathVariable("id") Long id,
            @Valid @ModelAttribute("student") Student student,
            BindingResult result,
            Model model) {

        student.setId(id);

        if (result.hasErrors()) {
            return "edit-student";
        }

        if (service.studentIdExists(student.getStudentId(), id)) {
            model.addAttribute("error", "This ID already exists");
            return "edit-student";
        }

        service.saveStudent(student);
        return "redirect:/students";
    }




    @GetMapping("/students/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("student", service.getStudentById(id));
        return "edit-student";
    }

//    @PostMapping("/students/update/{id}")
//    public String updateStudent(@PathVariable("id") Long id,
//                                @ModelAttribute("student") Student student) {
//        student.setId(id);
//        service.saveStudent(student);
//        return "redirect:/students";
//    }

    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable("id") Long id) {
        service.deleteStudent(id);
        return "redirect:/students";
    }
}

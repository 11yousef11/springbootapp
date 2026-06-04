package com.ysawwan.springbootapp.controllers;

import com.ysawwan.springbootapp.models.Student;
import com.ysawwan.springbootapp.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("/")
    public String showMainPage(Model model) {
        List<Student> students = service.getAllStudents();
        model.addAttribute("students", students);
        model.addAttribute("totalStudents", service.getTotalStudents());
        model.addAttribute("averageGrade", service.getAverageGrade());
        
        Student top = service.getTopStudent();
        model.addAttribute("topStudent", top != null ? top.getName() + " (" + top.getGrade() + ")" : "N/A");
        model.addAttribute("passRate", service.getPassRate() + "%");
        
        model.addAttribute("student", new Student());
        return "index";
    }

    @GetMapping("/students/add")
    public String redirectAddStudent() {
        return "redirect:/";
    }

    @GetMapping("/students/edit")
    public String redirectEditStudent() {
        return "redirect:/";
    }

    @PostMapping("/students/add")
    public String addStudent(@ModelAttribute("student") Student student, BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "Invalid input format or numeric overflow!");
            return "redirect:/";
        }
        
        if (student.getId() < 100000000 || student.getId() > 999999999) {
            redirectAttributes.addFlashAttribute("error", "Student ID must be exactly 9 digits!");
            return "redirect:/";
        }
        
        if (student.getName() == null || !student.getName().matches("^[a-zA-Z]+(\\s+[a-zA-Z]+)+$")) {
            redirectAttributes.addFlashAttribute("error", "Name must contain letters only, with a space between names!");
            return "redirect:/";
        }
        
        if (student.getGrade() < 0 || student.getGrade() > 100) {
            redirectAttributes.addFlashAttribute("error", "Grade must be an integer between 0 and 100!");
            return "redirect:/";
        }

        if (service.getStudentById(student.getId()) != null) {
            redirectAttributes.addFlashAttribute("error", "Student ID " + student.getId() + " already exists!");
            return "redirect:/";
        }
        service.saveStudent(student);
        redirectAttributes.addFlashAttribute("success", "Student created successfully!");
        return "redirect:/";
    }

    @PostMapping("/students/edit")
    public String editStudent(@ModelAttribute("student") Student student, BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("error", "Invalid input format or numeric overflow!");
            return "redirect:/";
        }

        if (student.getName() == null || !student.getName().matches("^[a-zA-Z]+(\\s+[a-zA-Z]+)+$")) {
            redirectAttributes.addFlashAttribute("error", "Name must contain letters only, with a space between names!");
            return "redirect:/";
        }
        
        if (student.getGrade() < 0 || student.getGrade() > 100) {
            redirectAttributes.addFlashAttribute("error", "Grade must be an integer between 0 and 100!");
            return "redirect:/";
        }

        if (service.getStudentById(student.getId()) == null) {
            redirectAttributes.addFlashAttribute("error", "Student not found!");
            return "redirect:/";
        }
        service.saveStudent(student);
        redirectAttributes.addFlashAttribute("success", "Student updated successfully!");
        return "redirect:/";
    }

    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable("id") int id, RedirectAttributes redirectAttributes) {
        Student student = service.getStudentById(id);
        if (student != null) {
            service.deleteStudent(id);
            redirectAttributes.addFlashAttribute("success", "Student deleted successfully!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Student not found!");
        }
        return "redirect:/";
    }
}
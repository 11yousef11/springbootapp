package com.ysawwan.springbootapp.services;

import com.ysawwan.springbootapp.models.Student;
import com.ysawwan.springbootapp.repositories.StudentRepository;

import lombok.NonNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(int id) {
        Optional<Student> student = repository.findById(id);
        return student.orElse(null);
    }

    public void saveStudent(@NonNull Student student) {
        repository.save(student);
    }

    public void deleteStudent(int id) {
        repository.deleteById(id);
    }

    public long getTotalStudents() {
        return repository.count();
    }

    public double getAverageGrade() {
        List<Student> students = repository.findAll();
        if (students.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Student s : students) {
            sum += s.getGrade();
        }
        double avg = sum / students.size();
        return Math.round(avg * 100.0) / 100.0;
    }

    public Student getTopStudent() {
        List<Student> students = repository.findAll();
        if (students.isEmpty()) {
            return null;
        }
        Student top = students.get(0);
        for (Student s : students) {
            if (s.getGrade() > top.getGrade()) {
                top = s;
            }
        }
        return top;
    }

    public double getPassRate() {
        List<Student> students = repository.findAll();
        if (students.isEmpty()) {
            return 0.0;
        }
        long passCount = 0;
        for (Student s : students) {
            if (s.getGrade() >= 60.0) {
                passCount++;
            }
        }
        double percentage = (double) passCount / students.size() * 100.0;
        return Math.round(percentage * 10.0) / 10.0;
    }
}
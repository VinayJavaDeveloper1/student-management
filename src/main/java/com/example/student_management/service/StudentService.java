package com.example.student_management.service;

import com.example.student_management.model.Student;
import com.example.student_management.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public List<Student> getStudents(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return repository.findAll();
        }
        keyword = keyword.trim();
        return repository.findByNameContainingIgnoreCaseOrStudentIdContainingIgnoreCase(keyword, keyword);
    }

//    public void saveStudent(Student student) {
//        repository.save(student);
//    }
public void saveStudent(Student student) {
    if (student.getStudentId() != null) {
        String sid = student.getStudentId().trim();
        student.setStudentId(sid.isEmpty() ? null : sid);
    }
    repository.save(student);
}

    public boolean studentIdExists(String studentId, Long currentId) {
        if (studentId == null || studentId.isBlank()) {
            return false;
        }
        return repository.findByStudentId(studentId.trim())
                .filter(s -> !s.getId().equals(currentId))
                .isPresent();
    }

    public Student getStudentById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
}
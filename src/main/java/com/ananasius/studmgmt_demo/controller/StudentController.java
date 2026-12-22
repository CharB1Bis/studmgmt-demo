package com.ananasius.studmgmt_demo.controller;

import java.net.URI;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ananasius.studmgmt_demo.DTO.CourseEnrollForm;
import com.ananasius.studmgmt_demo.DTO.StudentCourseResponse;
import com.ananasius.studmgmt_demo.DTO.StudentRegisterForm;
import com.ananasius.studmgmt_demo.DTO.StudentResponse;
import com.ananasius.studmgmt_demo.DTO.StudentUpdateForm;
import com.ananasius.studmgmt_demo.entity.Student;
import com.ananasius.studmgmt_demo.repository.StudentRepo;
import com.ananasius.studmgmt_demo.service.StudentService;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    private final StudentService studentService;

    StudentController(StudentRepo studentRepo, StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<StudentResponse> getAllStudents() {
        List<Student> students = studentService.findAllStudents();
        return studentService.toResponses(students);
    }

    @GetMapping("/{id}")
    public StudentResponse getStudent(@PathVariable int id) {
        Student student = studentService.findStudentById(id);
        return studentService.toResponse(student);
    }

    @PostMapping
    public ResponseEntity<StudentResponse> register(
            @Valid @RequestBody StudentRegisterForm form) {

        Student student = studentService.registerStudent(form.name(), form.classId());

        URI location = URI.create("/api/student/" + student.getId());
        return ResponseEntity.created(location).body(studentService.toResponse(student));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentResponse> update(
            @PathVariable int id,
            @Valid @RequestBody StudentUpdateForm form) {
        Student student = studentService.updateStudent(id, form.name(), form.classId());

        return ResponseEntity.ok(studentService.toResponse(student));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        studentService.deleteStudent(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/courses")
    public List<StudentCourseResponse> getStudentCourses(@PathVariable int id) {
        return studentService.findStudentCourses(id);
    }

    @PostMapping("/{id}/courses")
    public ResponseEntity<List<StudentCourseResponse>> enrollCourse(@PathVariable(value = "id") int studentId,
            @Valid @RequestBody CourseEnrollForm form) {
        studentService.enrollCourse(studentId, form.courseId());

        URI location = URI.create("/api/student/" + studentId + "/courses");

        return ResponseEntity.created(location).body(studentService.findStudentCourses(studentId));
    }

    @DeleteMapping("/{id}/courses/{courseId}")
    public ResponseEntity<Void> withdrawCourse(@PathVariable(value = "id") int StudentId,
            @PathVariable(value = "courseId") int CourseId) {
        studentService.withdrawCourse(StudentId, CourseId);

        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail handleIllegalArgument(IllegalArgumentException ex) {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                ex.getMessage());
    }

}

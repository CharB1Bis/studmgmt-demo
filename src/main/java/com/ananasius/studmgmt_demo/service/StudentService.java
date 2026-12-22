package com.ananasius.studmgmt_demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ananasius.studmgmt_demo.DTO.StudentCourseResponse;
import com.ananasius.studmgmt_demo.DTO.StudentResponse;
import com.ananasius.studmgmt_demo.entity.ClassEntity;
import com.ananasius.studmgmt_demo.entity.Course;
import com.ananasius.studmgmt_demo.entity.Student;
import com.ananasius.studmgmt_demo.entity.StudentCourseScore;
import com.ananasius.studmgmt_demo.entity.StudentCourseScoreId;
import com.ananasius.studmgmt_demo.repository.ClassEntityRepo;
import com.ananasius.studmgmt_demo.repository.CourseRepo;
import com.ananasius.studmgmt_demo.repository.StudentCourseScoreRepo;
import com.ananasius.studmgmt_demo.repository.StudentRepo;

@Service
public class StudentService {
    private final StudentRepo studentRepo;
    private final ClassEntityRepo classRepo;
    private final CourseRepo courseRepo;
    private final StudentCourseScoreRepo scoreRepo;

    public StudentService(StudentRepo studentRepo, ClassEntityRepo classRepo, CourseRepo courseRepo,
            StudentCourseScoreRepo scoreRepo) {
        this.studentRepo = studentRepo;
        this.classRepo = classRepo;
        this.courseRepo = courseRepo;
        this.scoreRepo = scoreRepo;
    }

    @Transactional(readOnly = true)
    public List<Student> findAllStudents() {
        return studentRepo.findAll();
    }

    @Transactional(readOnly = true)
    public Student findStudentById(int studentId) {
        if (studentId <= 0) {
            throw new IllegalArgumentException("Invalid student id!");
        }

        return studentRepo.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found!"));
    }

    @Transactional(readOnly = true)
    public List<Student> findStudentsByClassId(int classId) {
        if (classId <= 0) {
            throw new IllegalArgumentException("Invalid class id!");
        }

        ClassEntity classEntity = classRepo.findById(classId)
                .orElseThrow(() -> new IllegalArgumentException("Class not found!"));

        return studentRepo.findByClassEntity(classEntity);
    }

    @Transactional
    public Student updateStudentName(int studentId, String name) {
        if (name == null || name.isBlank() || name.length() > 50) {
            throw new IllegalArgumentException("Invalid student name!");
        }
        Student student = this.findStudentById(studentId);

        student.setName(name);
        return student;
    }

    @Transactional
    public Student transferStudent(int studentId, int classId) {
        if (classId <= 0) {
            throw new IllegalArgumentException("Invalid class id!");
        }
        Student student = this.findStudentById(studentId);
        ClassEntity classEntity = classRepo.findById(classId)
                .orElseThrow(() -> new IllegalArgumentException("Class not found!"));

        student.setClassEntity(classEntity);
        return student;
    }

    @Transactional
    public Student updateStudent(
            int studentId,
            String name,
            Integer classId) {
        Student student = this.findStudentById(studentId);

        if (name != null) {
            this.updateStudentName(studentId, name);
        }
        if (classId != null) {
            this.transferStudent(studentId, classId);
        }

        return student;
    }

    @Transactional
    public void deleteStudent(int studentId) {
        Student student = this.findStudentById(studentId);

        studentRepo.delete(student);
    }

    @Transactional
    public Student registerStudent(String name, int classId) {
        if (name == null || name.isBlank() || name.length() > 50) {
            throw new IllegalArgumentException("Invalid student name!");
        }

        ClassEntity classEntity = classRepo.findById(classId)
                .orElseThrow(() -> new IllegalArgumentException("Class not found!"));

        Student newStudent = new Student(name, classEntity);

        return studentRepo.save(newStudent);
    }

    @Transactional(readOnly = true)
    public List<StudentCourseResponse> findStudentCourses(int studentId) {
        findStudentById(studentId);

        return scoreRepo.findByStudent_Id(studentId)
                .stream()
                .map(this::toCourseResponse)
                .toList();
    }

    @Transactional
    public StudentCourseScore enrollCourse(int studentId, int courseId) {
        if (studentId <= 0 || courseId <= 0) {
            throw new IllegalArgumentException("Invalid student / course ID!");
        }

        Student student = studentRepo.findById(studentId).orElseThrow(
                () -> new IllegalArgumentException("Student not found!"));
        Course course = courseRepo.findById(courseId).orElseThrow(
                () -> new IllegalArgumentException("Course not found!"));
        if (scoreRepo.existsById(new StudentCourseScoreId(studentId, courseId))) {
            throw new IllegalArgumentException("Enrolled already!");
        }

        StudentCourseScore enrollment = new StudentCourseScore(student, course);

        return scoreRepo.save(enrollment);
    }

    @Transactional
    public void withdrawCourse(int studentId, int courseId) {
        if (studentId <= 0 || courseId <= 0) {
            throw new IllegalArgumentException("Invalid student / course ID!");
        }
        StudentCourseScore withdraw = scoreRepo.findById(new StudentCourseScoreId(studentId, courseId)).orElseThrow(
                () -> new IllegalArgumentException("Enrollment record not exist!"));
        if (withdraw.getScore() != null) {
            throw new IllegalArgumentException("Can not withdraw!");
        }

        scoreRepo.delete(withdraw);
    }

    @Transactional
    public StudentCourseScore updateScore(int studentId, int courseId, Integer score) {
        if (studentId <= 0 || courseId <= 0) {
            throw new IllegalArgumentException("Invalid student / course ID!");
        }
        if (score != null && (score < 0 || score > 100)) { // 記得處理 null
            throw new IllegalArgumentException("Invalid score!");
        }
        StudentCourseScore record = scoreRepo.findById(new StudentCourseScoreId(studentId, courseId)).orElseThrow(
                () -> new IllegalArgumentException("Enrollment record not exist!"));

        record.setScore(score);

        return record;
    }

    /* Mappers */
    public StudentResponse toResponse(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getClassEntity().getId());
    }

    public List<StudentResponse> toResponses(List<Student> students) {
        return students.stream().map(this::toResponse).toList();
    }

    private StudentCourseResponse toCourseResponse(StudentCourseScore record) {
        Course course = record.getCourse();

        return new StudentCourseResponse(
                course.getId(),
                course.getName(),
                course.getCredit(),
                record.getScore());
    }
}

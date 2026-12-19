package com.ananasius.studmgmt_demo.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.ananasius.studmgmt_demo.entity.ClassEntity;
import com.ananasius.studmgmt_demo.entity.Course;
import com.ananasius.studmgmt_demo.entity.Student;
import com.ananasius.studmgmt_demo.entity.StudentCourseScore;
import com.ananasius.studmgmt_demo.entity.StudentCourseScoreId;
import com.ananasius.studmgmt_demo.repository.ClassEntityRepo;
import com.ananasius.studmgmt_demo.repository.CourseRepo;
import com.ananasius.studmgmt_demo.repository.StudentCourseScoreRepo;
import com.ananasius.studmgmt_demo.repository.StudentRepo;

@SpringBootTest
public class StudentServiceTests {
    @PersistenceContext
    private EntityManager em;

    @Autowired
    private StudentService studentService;

    @Autowired
    private SwitchCourseService switchCourseService;

    @Autowired
    private StudentRepo studentRepo;

    @Autowired
    private ClassEntityRepo classRepo;

    @Autowired
    private CourseRepo courseRepo;

    @Autowired
    private StudentCourseScoreRepo scoreRepo;

    private ClassEntity createTestClass() {
        ClassEntity entity = new ClassEntity("Test Teacher");
        return classRepo.save(entity);
    }

    private Student createTestStudent() {
        ClassEntity classEntity = createTestClass();
        Student entity = new Student("Test Student", classEntity);
        return studentRepo.save(entity);
    }

    private Course createTestCourse() {
        Course entity = new Course("Test Course", 1);
        return courseRepo.save(entity);
    }

    @Test
    @Transactional
    void findStudentsByClassIdSuccessfully() {
        // Arrange
        Student student = createTestStudent();
        createTestStudent(); // 另一個班級的學生

        int studentId = student.getId();
        int classId = student.getClassEntity().getId();

        em.flush();
        em.clear();

        // Act
        var result = studentService.findStudentsByClassId(classId);

        // Assert
        assertEquals(1, result.size());
        assertEquals(studentId, result.getFirst().getId());
    }

    @Test
    @Transactional
    void transferStudentSuccessfully() {
        // Arrange
        Student student = createTestStudent();
        ClassEntity newClass = createTestClass();

        int studentId = student.getId();
        int newClassId = newClass.getId();

        // Act
        studentService.transferStudent(studentId, newClassId);

        em.flush();
        em.clear();

        // Assert
        Student stored = studentRepo.findById(studentId).orElseThrow();

        assertEquals(newClassId, stored.getClassEntity().getId());
    }

    @Test
    @Transactional
    void deleteStudentWithEnrollments() {
        // Arrange
        Student student = createTestStudent();
        Course course = createTestCourse();

        int studentId = student.getId();

        StudentCourseScore enrollment = new StudentCourseScore(student, course, 80);

        scoreRepo.saveAndFlush(enrollment);

        StudentCourseScoreId enrollmentId = new StudentCourseScoreId(studentId, course.getId());

        em.clear();

        // Act
        studentService.deleteStudent(studentId);

        em.flush();
        em.clear();

        // Assert
        assertFalse(studentRepo.existsById(studentId));
        assertFalse(scoreRepo.existsById(enrollmentId));
    }

    @Test
    @Transactional
    void registerStudentSuccessfully() {
        // Arrange
        ClassEntity testClass = new ClassEntity();
        testClass.setTeacher("Test Teacher");
        classRepo.save(testClass);

        // Act
        Student result = studentService.registerStudent(
                "Test Student", testClass.getId());

        // Assert
        assertEquals("Test Student", result.getName());
        assertEquals(testClass.getId(), result.getClassEntity().getId());
        assertTrue(result.getId() > 0);

        int studentId = result.getId();

        em.flush(); // 變更同步
        em.clear(); // 清除 Entity

        Student stored = studentRepo.findById(studentId).orElseThrow();

        assertEquals("Test Student", stored.getName());
        assertEquals(testClass.getId(), stored.getClassEntity().getId());
    }

    @Test
    @Transactional
    void rejectInvalidStudentName() {
        assertThrows(IllegalArgumentException.class,
                () -> studentService.registerStudent(null, 1));
        assertThrows(IllegalArgumentException.class,
                () -> studentService.registerStudent("", 1));
        assertThrows(IllegalArgumentException.class,
                () -> studentService.registerStudent("    ", 1));

    }

    @Test
    @Transactional
    void rejectDuplicateEnrollment() {
        // Arrange
        Student student = createTestStudent();
        Course course = createTestCourse();
        StudentCourseScore enrollment = new StudentCourseScore(student, course);

        scoreRepo.saveAndFlush(enrollment);

        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> studentService.enrollCourse(student.getId(), course.getId()));
    }

    @Test
    @Transactional
    void rejectWithdrawalAfterGrading() {
        // Arrange
        Student student = createTestStudent();
        Course course = createTestCourse();
        StudentCourseScore enrollment = new StudentCourseScore(student, course, 100);
        scoreRepo.saveAndFlush(enrollment);

        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> studentService.withdrawCourse(student.getId(), course.getId()));

        StudentCourseScoreId id = new StudentCourseScoreId(student.getId(), course.getId());

        em.flush();
        em.clear();

        StudentCourseScore remaining = scoreRepo.findById(id)
                .orElseThrow();

        assertEquals(100, remaining.getScore());
    }

    @Test
    void switchCourseShouldRollbackOnFailure() {
        // Arrange
        ClassEntity testClass = createTestClass();
        Student student = null;
        Course course = null;

        try {
            student = studentRepo.save(
                    new Student("Test Student", testClass));

            course = createTestCourse();

            int studentId = student.getId();
            int courseId = course.getId();
            int invalidCourseId = Integer.MAX_VALUE;

            StudentCourseScoreId enrollmentId = new StudentCourseScoreId(studentId, courseId);

            studentService.enrollCourse(studentId, courseId);

            assertFalse(courseRepo.existsById(invalidCourseId));
            assertTrue(scoreRepo.existsById(enrollmentId));

            // Act & Assert
            IllegalArgumentException ex = assertThrows(
                    IllegalArgumentException.class,
                    () -> switchCourseService.switchCourse(
                            studentId, courseId, invalidCourseId));

            assertEquals("Course not found!", ex.getMessage());

            // Verify rollback
            assertTrue(scoreRepo.existsById(enrollmentId));

        } finally {
            // Cleanup
            if (student != null && course != null) {
                StudentCourseScoreId id = new StudentCourseScoreId(
                        student.getId(), course.getId());

                if (scoreRepo.existsById(id)) {
                    scoreRepo.deleteById(id);
                }
            }

            if (student != null) {
                studentRepo.deleteById(student.getId());
            }

            if (course != null) {
                courseRepo.deleteById(course.getId());
            }

            classRepo.deleteById(testClass.getId());
        }
    }
}

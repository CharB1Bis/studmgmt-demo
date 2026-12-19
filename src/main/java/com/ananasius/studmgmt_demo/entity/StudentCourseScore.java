package com.ananasius.studmgmt_demo.entity;

import jakarta.persistence.*;

@Entity
@Table(schema = "dbo", name = "studentCourseScore")
public class StudentCourseScore {

    @EmbeddedId
    private StudentCourseScoreId id = new StudentCourseScoreId();

    @MapsId("StudentId")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @MapsId("CourseId")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @Column(name = "score", nullable = true)
    private Integer score;

    public StudentCourseScore() {
    }

    public StudentCourseScore(Student student, Course course) {
        this(student, course, null);
    }

    public StudentCourseScore(Student student, Course course, Integer score) {
        this.student = student;
        this.course = course;
        this.score = score;
    }

    public StudentCourseScoreId getId() {
        return id;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    @Override
    public String toString() {
        return "StudentCourseScore [id=" + id + ", score=" + score + "]";
    }

}

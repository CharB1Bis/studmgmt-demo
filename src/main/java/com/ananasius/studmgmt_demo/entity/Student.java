package com.ananasius.studmgmt_demo.entity;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.Nationalized;

import jakarta.persistence.*;

@Entity
@Table(schema = "dbo", name = "student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private int id;

    @Nationalized
    @Column(name = "student_name", nullable = false, length = 50)
    private String name;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "class_id", nullable = false)
    private ClassEntity classEntity;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StudentCourseScore> courses = new ArrayList<>();

    public Student() {
    }

    public Student(String name, ClassEntity classEntity) {
        this.name = name;
        this.classEntity = classEntity;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ClassEntity getClassEntity() {
        return classEntity;
    }

    public void setClassEntity(ClassEntity classEntity) {
        this.classEntity = classEntity;
    }

    public List<StudentCourseScore> getCourses() {
        return courses;
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", classEntity=" + classEntity.getId() + ",%n courses="
                + courses + "]";
    }

}

package com.ananasius.studmgmt_demo.entity;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.Nationalized;

import jakarta.persistence.*;

@Entity
@Table(schema = "dbo", name = "[class]")
public class ClassEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "class_id")
    private int id;

    @Nationalized
    @Column(name = "teacher", nullable = false, length = 50)
    private String teacher;

    @OneToMany(mappedBy = "classEntity")
    private List<Student> students = new ArrayList<>();

    public ClassEntity() {
    }

    public ClassEntity(String teacher) {
        this.teacher = teacher;
    }

    public int getId() {
        return id;
    }

    public String getTeacher() {
        return teacher;
    }

    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }

    public List<Student> getStudents() {
        return students;
    }

    @Override
    public String toString() {
        return "ClassEntity [id=" + id + ", teacher=" + teacher + "]";
    }

}

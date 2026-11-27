package com.ananasius.studmgmt_demo.entity;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.Nationalized;

import jakarta.persistence.*;

@Entity
@Table(schema = "dbo", name = "course")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private int id;

    @Nationalized
    @Column(name = "course_name", nullable = false, length = 100)
    private String name;

    @Column(name = "course_credit", nullable = false)
    private int credit;

    @OneToMany(mappedBy = "course")
    private List<StudentCourseScore> students = new ArrayList<>();

    public Course() {
    }

    public Course(String name, int credit) {
        this.name = name;
        this.credit = credit;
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

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public List<StudentCourseScore> getStudents() {
        return students;
    }

    @Override
    public String toString() {
        return "Course [id=" + id + ", name=" + name + ", credit=" + credit + ",%n students=" + students + "]";
    }

}

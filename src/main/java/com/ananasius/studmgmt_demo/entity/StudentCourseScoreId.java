package com.ananasius.studmgmt_demo.entity;

import java.io.Serializable;

import jakarta.persistence.*;

@Embeddable
public class StudentCourseScoreId implements Serializable {

    @Column(name = "student_id")
    private Integer StudentId;

    @Column(name = "course_id")
    private Integer CourseId;

    public Integer getStudentId() {
        return StudentId;
    }

    public Integer getCourseId() {
        return CourseId;
    }

    public StudentCourseScoreId() {
    }

    public StudentCourseScoreId(Integer studentId, Integer courseId) {
        this.StudentId = studentId;
        CourseId = courseId;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((StudentId == null) ? 0 : StudentId.hashCode());
        result = prime * result + ((CourseId == null) ? 0 : CourseId.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        StudentCourseScoreId other = (StudentCourseScoreId) obj;
        if (StudentId == null) {
            if (other.StudentId != null)
                return false;
        } else if (!StudentId.equals(other.StudentId))
            return false;
        if (CourseId == null) {
            if (other.CourseId != null)
                return false;
        } else if (!CourseId.equals(other.CourseId))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Id [studentId=" + StudentId + ", CourseId=" + CourseId + "]";
    }

}

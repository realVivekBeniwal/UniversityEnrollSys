package org.example;

import java.util.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Student extends Person {

    private int studentId;
    private List<String> enrolledCourses=new ArrayList<>();
    public static int studentCount=0;
    private static final Logger log=LogManager.getLogger(Student.class);

    public Student(String name,int age,int studentId){
        super(name,age);
        this.studentId=studentId;
        studentCount++;
        log.info("Student Created "+studentId);
    }

    public void enrollCourse(String course){
        enrolledCourses.add(course);
        log.info("Course Enrolled "+course+" for "+studentId);
    }

    public List<String> getEnrolledCourses(){
        return enrolledCourses;
    }

    public int getStudentId(){
        return studentId;
    }

    @Override
    public String getDetails(){
        return "Student ID: "+studentId+", Name: "+getName()+", Age: "+getAge()+", Courses: "+enrolledCourses;
    }
}



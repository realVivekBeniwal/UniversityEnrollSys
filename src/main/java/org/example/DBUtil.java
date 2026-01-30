package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.*;

public class DBUtil {
    private static final Logger log = LogManager.getLogger(DBUtil.class);
    public static void main(String[] args) throws Exception{
        String url = "jdbc:mysql://localhost:3306/university";
        String user = "root";
        String password = "Vivek@2005";
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("Database connection estabilished");
            System.out.println(conn);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        Scanner sc=new Scanner(System.in);
        log.info("Application Started");

        System.out.println("Enter number of operations");
        int n=Integer.parseInt(sc.nextLine());

        StudentDAO dao=new StudentDAO();

        for(int i=0;i<n;i++){

            System.out.println("Enter command (ADD name age id | VIEW_ALL | DELETE id | ENROLL id Mathematics,Physics,Chemistry)");
            String line=sc.nextLine();
            log.info("Input Command: "+line);

            String[] arr=line.split(" ");

            if(arr[0].equalsIgnoreCase("ADD")){

                String name=arr[1];
                int age=Integer.parseInt(arr[2]);
                int id=Integer.parseInt(arr[3]);

                if(age<18){
                    System.out.println("Invalid age");
                    log.warn("Invalid age entered for "+id);
                }
                else{
                    Student s=new Student(name,age,id);
                    dao.addStudent(s);
                    System.out.println("Student added successfully");
                    log.info("Student Inserted "+id);
                }
            }

            if(arr[0].equalsIgnoreCase("VIEW_ALL")){
                log.info("Fetching all students");
                List<Student> list=dao.viewAll();
                for(Student s:list){
                    System.out.println(s.getDetails());
                }
            }

            if(arr[0].equalsIgnoreCase("DELETE")){
                int id=Integer.parseInt(arr[1]);
                dao.deleteStudent(id);
                System.out.println("Student deleted successfully");
                log.info("Student Deleted "+id);
            }
            if(arr[0].equalsIgnoreCase("ENROLL")){

                int id=Integer.parseInt(arr[1]);
                String course=arr[2];

                boolean status=dao.enrollStudent(id,course);

                if(status){
                    System.out.println("Enrolled successfully");
                }
                else{
                    System.out.println("Course is full");
                }
            }
        }
    }
}
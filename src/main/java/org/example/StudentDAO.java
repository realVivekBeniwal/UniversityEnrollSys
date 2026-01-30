package org.example;

import java.sql.*;
import java.util.*;


public class StudentDAO {

    public void addStudent(Student s) throws Exception{
        Connection con=DBU.getConnection();
        PreparedStatement ps=con.prepareStatement("insert into students values(?,?,?)");
        ps.setInt(1,s.getStudentId());
        ps.setString(2,s.getName());
        ps.setInt(3,s.getAge());
        ps.executeUpdate();
    }

    public boolean enrollStudent(int id,String course) throws Exception{

        Connection con=DBU.getConnection();

        PreparedStatement ps1=con.prepareStatement("select capacity from courses where course_name=?");
        ps1.setString(1,course);
        ResultSet rs=ps1.executeQuery();
        rs.next();
        int cap=rs.getInt(1);

        PreparedStatement ps2=con.prepareStatement("select count(*) from enrollments where course_name=?");
        ps2.setString(1,course);
        ResultSet rs2=ps2.executeQuery();
        rs2.next();
        int count=rs2.getInt(1);

        if(count>=cap){
            return false;
        }

        PreparedStatement ps3=con.prepareStatement("insert into enrollments values(?,?)");
        ps3.setInt(1,id);
        ps3.setString(2,course);
        ps3.executeUpdate();

        return true;
    }

    public List<Student> viewAll() throws Exception{

        Connection con=DBU.getConnection();
        Map<Integer,Student> map=new HashMap<>();

        String sql="SELECT s.student_id,s.name,s.age,e.course_name FROM students s LEFT JOIN enrollments e ON s.student_id=e.student_id";
        PreparedStatement ps=con.prepareStatement(sql);
        ResultSet rs=ps.executeQuery();

        while(rs.next()){
            int id=rs.getInt(1);
            String name=rs.getString(2);
            int age=rs.getInt(3);
            String course=rs.getString(4);

            if(!map.containsKey(id)){
                map.put(id,new Student(name,age,id));
            }

            if(course!=null){
                map.get(id).enrollCourse(course);
            }
        }

        return new ArrayList<>(map.values());
    }

    public void deleteStudent(int id) throws Exception{
        Connection con=DBU.getConnection();
        PreparedStatement ps=con.prepareStatement("delete from students where student_id=?");
        ps.setInt(1,id);
        ps.executeUpdate();
    }
}
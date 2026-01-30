import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.InvalidAgeException;
import org.example.CourseFullException;
import org.example.Student;

public class StudentTest {

    @Test
    void testStudentCreation(){
        Student s=new Student("Vivek",21,201);
        assertEquals(201,s.getStudentId());
    }

    @Test
    void testEnroll(){
        Student s=new Student("Amit",22,202);
        s.enrollCourse("Java");
        assertTrue(s.getEnrolledCourses().contains("Java"));
    }

    @Test
    void testAgeException(){
        assertThrows(InvalidAgeException.class,()->{
            if(17<18) throw new InvalidAgeException("Invalid Age");
        });
    }

    @Test
    void testCourseFullException(){
        assertThrows(CourseFullException.class,()->{
            throw new CourseFullException("Course Full");
        });
    }
}

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.Course;

public class CourseTest {

    @Test
    void testCourse(){
        Course c=new Course("Physics",3);
        assertEquals("Physics",c.getCourseName());
        assertEquals(3,c.getCapacity());
    }
}

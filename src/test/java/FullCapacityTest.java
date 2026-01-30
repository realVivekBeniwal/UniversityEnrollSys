import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.StudentDAO;

public class FullCapacityTest {

    @Test
    void testFullCourse() throws Exception{
        StudentDAO dao=new StudentDAO();
        dao.enrollStudent(101,"Chemistry");
        boolean status=dao.enrollStudent(102,"Chemistry");
        assertFalse(status);
    }
}

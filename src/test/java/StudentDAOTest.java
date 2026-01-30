import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.StudentDAO;
import org.example.Student;

public class StudentDAOTest {

    @Test
    void testInsertAndView() throws Exception{
        StudentDAO dao=new StudentDAO();
        Student s=new Student("Test",22,301);
        dao.addStudent(s);
        assertTrue(dao.viewAll().size()>0);
    }

    @Test
    void testEnroll() throws Exception{
        StudentDAO dao=new StudentDAO();
        dao.enrollStudent(301,"Mathematics");
        assertTrue(true);
    }

    @Test
    void testDelete() throws Exception{
        StudentDAO dao=new StudentDAO();
        dao.deleteStudent(301);
        assertTrue(true);
    }
}


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.example.StudentDAO;
import org.example.Student;

public class ViewJoinTest {

    @Test
    void testJoin() throws Exception{
        StudentDAO dao=new StudentDAO();
        Student s=new Student("Join",22,900);
        dao.addStudent(s);
        dao.enrollStudent(900,"Mathematics");
        assertTrue(dao.viewAll().stream().anyMatch(x->x.getStudentId()==900));
    }
}

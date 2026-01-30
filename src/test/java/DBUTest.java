import org.example.DBU;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class DBUTest {

    @Test
    void testConnection() throws Exception{
        assertNotNull(DBU.getConnection());
    }
}

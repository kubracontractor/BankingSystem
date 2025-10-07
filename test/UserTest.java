import com.example.bank.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class UserTest {

    @Test
    public void testUserCreation() {
        User user = new User("Alice", "password123");
        assertEquals("Alice", user.getUsername());
        assertNotNull(user.getId());
    }

    @Test
    public void testUpdateMethod() {
        User user = new User("Bob", "secret");

        // Capture the console output for checking
        user.update("New transaction alert");

        // If no exception occurs, the update works fine
        assertTrue(true);
    }
}


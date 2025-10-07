import com.example.bank.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class AccountTest {

    @Test
    public void testDeposit() {
        User user = new User("Alice", "password123");
        Account account = new Account(user);

        account.deposit(200);

        assertEquals(200.0, account.getBalance(), 0.001);
    }

    @Test
    public void testWithdrawValidAmount() {
        User user = new User("Alice", "password123");
        Account account = new Account(user);

        account.deposit(300);
        account.withdraw(100);

        assertEquals(200.0, account.getBalance(), 0.001);
    }

    @Test
    public void testWithdrawInvalidAmount() {
        User user = new User("Alice", "password123");
        Account account = new Account(user);

        account.deposit(100);
        account.withdraw(200); // should fail

        // Balance should remain 100
        assertEquals(100.0, account.getBalance(), 0.001);
    }
}


import com.example.bank.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class BankTest {

    @Test
    public void testSingletonInstance() {
        Bank bank1 = Bank.getInstance();
        Bank bank2 = Bank.getInstance();

        assertSame(bank1, bank2); // Both should be the same object
    }

    @Test
    public void testRegisterUser() {
        Bank bank = Bank.getInstance();
        User user = bank.registerUser("Charlie", "pass123");

        assertNotNull(user);
        assertEquals("Charlie", user.getUsername());
    }

    @Test
    public void testCreateAccount() {
        Bank bank = Bank.getInstance();
        User user = bank.registerUser("David", "mypass");
        Account account = bank.createAccount(user);

        assertNotNull(account);
        assertEquals(user, account.getOwner());
    }
}


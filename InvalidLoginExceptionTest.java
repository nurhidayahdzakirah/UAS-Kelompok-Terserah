package bank_sampah;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class InvalidLoginExceptionTest {
    @Test
    void testInvalidLoginExceptionThrown() {
        assertThrows(
                InvalidLoginException.class,
                () -> {
                    throw new InvalidLoginException("Username atau password salah");
                }
        );
    }
}
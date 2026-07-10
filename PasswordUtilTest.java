package bank_sampah;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PasswordUtilTest {

    private String password;

    @BeforeEach
    void setup() {
        password = "admin123";
    }

    @Test
    void testHashTidakNull() {
        String hash = PasswordUtil.hash(password);

        assertNotNull(
                hash,
                "Hash password tidak boleh null"
        );
    }

    @Test
    void testHashKonsisten() {
        String hash1 = PasswordUtil.hash(password);
        String hash2 = PasswordUtil.hash(password);

        assertEquals(
                hash1,
                hash2,
                "Hash password harus konsisten"
        );
    }

    @Test
    void testHashBerbeda() {
        String hash1 = PasswordUtil.hash(password);
        String hash2 = PasswordUtil.hash("passwordLain");

        assertNotEquals(
                hash1,
                hash2,
                "Hash password berbeda tidak boleh sama"
        );
    }
}
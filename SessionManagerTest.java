package bank_sampah;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SessionManagerTest {

    @Test
    void testSessionTidakNull() {
        SessionManager session = new SessionManager();
        assertNotNull(session);
    }
}
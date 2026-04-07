package main.najah.test;

import main.najah.code.UserService;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("user service security tests")
public class UserServiceTest {

  UserService service;

    @BeforeAll
    static void init() { System.out.println("setup complete"); }

    @BeforeEach
    void setup() { service = new UserService(); }

    @Test
    @DisplayName("valid authentication")
    void AuthTest() {
        assertTrue(service.authenticate("admin", "1234"));
    }

    @Test
    @DisplayName("email format validation")
    void EmailTest() {
        assertTrue(service.isValidEmail("test@najah.edu"));
        assertFalse(service.isValidEmail("wrong-email"));
    }

    @Test
    @Disabled("need to fix for null usernames")
    void failingTest() {
        assertTrue(service.authenticate(null, null));
    }

    @AfterEach
    void tearDown() { System.out.println("test case finished"); }
}
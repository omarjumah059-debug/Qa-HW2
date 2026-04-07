package main.najah.test;

import main.najah.code.Calculator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("calculator tests")
public class CalculatorTest {

 Calculator calc = new Calculator();

    @Test
    @Order(1)
    @DisplayName("test addition")
    void AddTest() {
        assertAll("addition verify",
            () -> assertEquals(10, calc.add(5, 5)),
            () -> assertEquals(0, calc.add(-1, 1))
        );
    }

    @ParameterizedTest
    @Order(2)
    @CsvSource({"10, 2, 5", "20, 4, 5", "9, 3, 3"})
    @DisplayName("division test")
    void DivideTest(int a, int b, int res) {
        assertEquals(res, calc.divide(a, b));
    }

    @Test
    @Order(3)
    @DisplayName("divide by zero")
    void DivideByZeroTest() {
        assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
    }

    @Test
    @Order(4)
    @Timeout(value = 500, unit = TimeUnit.MILLISECONDS)
    @DisplayName("factorial speed test")
    void FactorialTest() {
        assertEquals(120, calc.factorial(5));
    }
}
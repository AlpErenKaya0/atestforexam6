
import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeout;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.jupiter.api.Assumptions.assumeTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class) 
@DisplayName("Comprehensive Bank Service Unit Tests")
class BankServiceTest {

    BankService service;
    String environment = "DEVELOPMENT"; 

    @BeforeEach
    void setup() {
        service = new BankService();
        System.out.println("Setup: Initialized BankService before test.");
    }

    @AfterEach
    void cleanup() {
        System.out.println("Cleanup: Test execution completed.");
    }

    @Test
    @Order(1)
    @Tag("Smoke")
    @DisplayName("Verify Basic Currency Conversion")
    void testBasicConversion() {
        double result = service.convert(100.0, 1.5);
        assertEquals(150.0, result, "The conversion result is incorrect!");
    }

    @ParameterizedTest
    @ValueSource(doubles = {1.2, 2.5, 3.0})
    @Order(2)
    @Tag("Parameterized")
    @DisplayName("Test with Multiple Rates using ValueSource")
    void testMultipleRates(double rate) {
        assertTrue(service.convert(10, rate) > 0);
    }

    @ParameterizedTest
    @CsvSource({
        "100, 2.0, 200.0",
        "50, 4.0, 200.0",
        "10, 0.5, 5.0"
    })
    @Order(3)
    @Tag("Parameterized")
    @DisplayName("Test with CSV Data (Amount, Rate, Expected)")
    void testWithCsvSource(double amount, double rate, double expected) {
        assertEquals(expected, service.convert(amount, rate));
    }

    @Test
    @Order(4)
    @Tag("Exception")
    @DisplayName("Ensure Exception is Thrown for Negative Rates")
    void testInvalidRateException() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.convert(100, -5.0);
        });
    }

    @Test
    @Order(5)
    @DisplayName("Verify Object Identity using assertSame")
    void testObjectIdentity() {
        BankService reference = service;
        assertSame(service, reference, "Both variables must point to the same object instance.");
    }

    @RepeatedTest(3)
    @Order(6)
    @DisplayName("Stability Check: Repeated Execution")
    void testRepeatedly() {
        assertNotNull(service, "Service instance should not be null during repetition.");
    }

    @Test
    @Order(7)
    @DisplayName("Conditional Test based on Environment Assumption")
    void testOnlyOnDevelopment() {
        assumeTrue(environment.equals("DEVELOPMENT"), "Environment is not DEV, skipping test.");
        assertEquals(10, 5 + 5);
    }

    @Test
    @Order(8)
    @Tag("Performance")
    @DisplayName("Performance Check: Ensure Conversion is Fast")
    void testConversionTimeout() {
        assertTimeout(Duration.ofMillis(50), () -> {
            service.convert(1000000, 1.25);
        });
    }

    @Test
    @Disabled("Functionality pending: Feature under construction")
    @Order(9)
    void disabledTest() {
        fail("This test should be skipped and never execute.");
    }

    @Test
    @Order(10)
    @Tag("Critical")
    @DisplayName("Grouped Assertions for Bulk Validation")
    void testBulkAssertions() {
        assertAll("Calculation Integrity",
            () -> assertEquals(20, service.convert(10, 2)),
            () -> assertNotNull(service),
            () -> assertTrue(service.convert(1, 1) > 0)
        );
    }
}
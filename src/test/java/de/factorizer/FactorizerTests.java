package de.factorizer;

import org.junit.jupiter.api.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class FactorizerTests {

    private final Factorizer f = Factorizer.getInstance();

    /**
     * Test regular cases: n=1, n=2, n=3, n=4, n=27, n=65536, n=10952347, n=100000039 (prime).
     */
    @Test
    @Order(100)
    void test100_factorize_regular_cases() {
        assertEquals(List.of(1), f.factorize(1));
        assertEquals(List.of(2), f.factorize(2));
        assertEquals(List.of(3), f.factorize(3));
        assertEquals(List.of(2, 2), f.factorize(4));
        assertEquals(List.of(3, 3, 3), f.factorize(27));
        assertEquals(
                List.of(2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2),
                f.factorize(65536)
        );
        assertEquals(List.of(7, 23, 59, 1153), f.factorize(10952347));
        assertEquals(List.of(100000039), f.factorize(100000039)); // prime
    }

    /**
     * Test valid corner cases: n=0, n=2147483646 (MAX_INT-1), n=2147483647 (MAX_INT).
     */
    @Test
    @Order(200)
    void test200_factorize_corner_cases() {
        assertEquals(List.of(0), f.factorize(0));
        // 2147483646 = 2 * 3 * 3 * 7 * 11 * 31 * 151 * 331
        assertEquals(List.of(2, 3, 3, 7, 11, 31, 151, 331), f.factorize(2147483646));
        // 2147483647 ist prim (Mersenne)
        assertEquals(List.of(2147483647), f.factorize(2147483647));
    }

    /**
     * Test (invalid) exception cases -> IllegalArgumentException mit Message:
     * "illegal negative parameter: n".
     */
    @Test
    @Order(300)
    void test300_factorize_exception_cases() {
        IllegalArgumentException ex1 = assertThrows(IllegalArgumentException.class, () -> f.factorize(-1));
        assertEquals("illegal negative parameter: n", ex1.getMessage());

        IllegalArgumentException ex2 = assertThrows(IllegalArgumentException.class, () -> f.factorize(-10));
        assertEquals("illegal negative parameter: n", ex2.getMessage());

        IllegalArgumentException ex3 = assertThrows(IllegalArgumentException.class, () -> f.factorize(Integer.MIN_VALUE));
        assertEquals("illegal negative parameter: n", ex3.getMessage());
    }
}

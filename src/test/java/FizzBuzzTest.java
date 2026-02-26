import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class FizzBuzzTest {
    @Test
    void testFizzBuzzReturnsNumber() {
        assertEquals("1", FizzBuzz.fizzbuzz(1));
    }

    @Test
    void testFizzBuzzMultiplo3() {
        assertEquals("Fizz", FizzBuzz.fizzbuzz(3));
    }

    @Test
    void testFizzBuzzMultiplo5() {
        assertEquals("Buzz", FizzBuzz.fizzbuzz(5));
    }

    @Test
    void testFizzBuzzMultiplo3y5() {
        assertEquals("FizzBuzz", FizzBuzz.fizzbuzz(15));
    }

    @Test
    void testFizzBuzzNumeroNormal() {
        assertEquals("7", FizzBuzz.fizzbuzz(7));
    }

    @Test
    void testFizzBuzzMultiplo30() {
        assertEquals("FizzBuzz", FizzBuzz.fizzbuzz(30));
    }

     @Test
    void testFizzBuzzMultiplo3Negativo() {
        assertEquals("Fizz", FizzBuzz.fizzbuzz(-9));
    }

    @Test
    void testFizzBuzzMultiplo5Negativo() {
        assertEquals("Buzz", FizzBuzz.fizzbuzz(-20));
    }

    @Test
    void testFizzBuzzMultiplo3y5Negativo() {
        assertEquals("FizzBuzz", FizzBuzz.fizzbuzz(-45));
    }

    @Test
    void testFizzBuzzCero() {
        assertEquals("FizzBuzz", FizzBuzz.fizzbuzz(0));
    }
}
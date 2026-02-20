import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FractionTest {

    @Test
    void testAdd()
    {
        Fraction f1 = new Fraction(1, 2);
        Fraction f2 = new Fraction(1, 3);

        Fraction result = f1.add(f2);
        assertEquals(new Fraction(5, 6), result);

        Fraction f3 = new Fraction(1, 4);
        Fraction f4 = new Fraction(1, 4);

        Fraction resultSimplified = f3.add(f4);
        assertEquals(new Fraction(1, 2), resultSimplified);
    }

    @Test
    void testSubtract()
    {
        Fraction f1 = new Fraction(1, 2);
        Fraction f2 = new Fraction(1, 3);

        Fraction result = f1.subtract(f2);
        assertEquals(new Fraction(1, 6), result);


        Fraction f3 = new Fraction(3, 4);
        Fraction f4 = new Fraction(3, 4);

        Fraction resultZero = f3.subtract(f4);
        assertEquals(new Fraction(0, 1), resultZero);
    }

    @Test
    void testMultiply()
    {
        Fraction f1 = new Fraction(1, 2);
        Fraction f2 = new Fraction(2, 3);

        Fraction result = f1.multiply(f2);
        assertEquals(new Fraction(1, 3), result);
    }

    @Test
    void testDivide()
    {
        Fraction f1 = new Fraction(1, 2);
        Fraction f2 = new Fraction(1, 3);

        Fraction result = f1.divide(f2);
        assertEquals(new Fraction(3, 2), result);


        Fraction zeroFraction = new Fraction(0, 5);
        assertThrows(IllegalArgumentException.class, () -> {
            f1.divide(zeroFraction);
        });
    }
}
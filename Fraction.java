import java.util.Objects;

public class Fraction {

    private int numerator;
    private int denominator;

    public Fraction(int num, int denom)
    {
        if (denominator == 0)
        {
            throw new IllegalArgumentException("Знаменатель не может быть равен нулю.");
        }
        numerator = num;
        denominator = denom;
        simplify();
    }

    private int gcd(int a, int b)
    {
        return b == 0 ? a : gcd(b, a % b);
    }

    private void simplify()
    {
        int commonDivisor = gcd(Math.abs(numerator), Math.abs(denominator));
        numerator /= commonDivisor;
        denominator /= commonDivisor;

        if (denominator < 0)
        {
            numerator = -numerator;
            denominator = -denominator;
        }
    }

    public Fraction add(Fraction other)
    {
        int newNumerator = this.numerator * other.denominator + other.numerator * this.denominator;
        int newDenominator = this.denominator * other.denominator;
        return new Fraction(newNumerator, newDenominator);
    }

    public Fraction subtract(Fraction other)
    {
        int newNumerator = this.numerator * other.denominator - other.numerator * this.denominator;
        int newDenominator = this.denominator * other.denominator;
        return new Fraction(newNumerator, newDenominator);
    }

    public Fraction multiply(Fraction other)
    {
        int newNumerator = this.numerator * other.numerator;
        int newDenominator = this.denominator * other.denominator;
        return new Fraction(newNumerator, newDenominator);
    }

    public Fraction divide(Fraction other)
    {
        if (other.numerator == 0)
        {
            throw new IllegalArgumentException("Нельзя делить на нулевую дробь.");
        }
        int newNumerator = this.numerator * other.denominator;
        int newDenominator = this.denominator * other.numerator;
        return new Fraction(newNumerator, newDenominator);
    }

    @Override
    public boolean equals(Object o)
    {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Fraction fraction = (Fraction) o;
        return numerator == fraction.numerator && denominator == fraction.denominator;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(numerator, denominator);
    }

    @Override
    public String toString()
    {
        return numerator + "/" + denominator;
    }
}
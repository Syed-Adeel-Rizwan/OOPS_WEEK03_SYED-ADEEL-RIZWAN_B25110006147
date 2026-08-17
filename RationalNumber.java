public class RationalNumber {
    private int num;
    private int den;

    public RationalNumber() {
        this.num = 0;
        this.den = 1;
    }

    public RationalNumber(int num, int den) {
        if (den == 0) throw new IllegalArgumentException("Denominator cannot be 0");
        this.num = num;
        this.den = den;
        reduce();
    }

    public RationalNumber(RationalNumber r) {
        this.num = r.num;
        this.den = r.den;
    }

    private void reduce() {
        if (den < 0) {
            num = -num;
            den = -den;
        }
        int divisor = findGcd(Math.abs(num), Math.abs(den));
        num /= divisor;
        den /= divisor;
    }

    private int findGcd(int x, int y) {
        if (y == 0) return x;
        return findGcd(y, x % y);
    }

    public int getNumerator() { return num; }
    public int getDenominator() { return den; }

    public void setNumerator(int n) {
        this.num = n;
        reduce();
    }

    public void setDenominator(int d) {
        if (d == 0) throw new IllegalArgumentException("Denominator cannot be 0");
        this.den = d;
        reduce();
    }

    public RationalNumber add(RationalNumber r) {
        int n = this.num * r.den + r.num * this.den;
        int d = this.den * r.den;
        return new RationalNumber(n, d);
    }

    public RationalNumber subtract(RationalNumber r) {
        int n = this.num * r.den - r.num * this.den;
        int d = this.den * r.den;
        return new RationalNumber(n, d);
    }

    @Override
    public String toString() {
        if (den == 1) return Integer.toString(num);
        return num + "/" + den;
    }
}

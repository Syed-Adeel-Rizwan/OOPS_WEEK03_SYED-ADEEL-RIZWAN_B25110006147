public class ComplexNumber {
    private double re;
    private double im;

    public ComplexNumber() {
        this.re = 0;
        this.im = 0;
    }

    public ComplexNumber(double re, double im) {
        this.re = re;
        this.im = im;
    }

    public ComplexNumber(ComplexNumber c) {
        this.re = c.re;
        this.im = c.im;
    }

    public double getReal() {
        return re;
    }

    public double getImaginary() {
        return im;
    }

    public void setReal(double r) {
        this.re = r;
    }

    public void setImaginary(double i) {
        this.im = i;
    }

    public ComplexNumber add(ComplexNumber c) {
        return new ComplexNumber(this.re + c.re, this.im + c.im);
    }

    public ComplexNumber subtract(ComplexNumber c) {
        return new ComplexNumber(this.re - c.re, this.im - c.im);
    }

    public ComplexNumber multiply(ComplexNumber c) {
        double newRe = (this.re * c.re) - (this.im * c.im);
        double newIm = (this.re * c.im) + (this.im * c.re);
        return new ComplexNumber(newRe, newIm);
    }

    @Override
    public String toString() {
        if (im < 0) {
            return String.format("%.1f - %.1fi", re, Math.abs(im));
        } else {
            return String.format("%.1f + %.1fi", re, im);
        }
    }
}

public class Triangle {
    private Point vertexA;
    private Point vertexB;
    private Point vertexC;

    public Triangle() {
        this.vertexA = new Point();
        this.vertexB = new Point();
        this.vertexC = new Point();
    }

    public Triangle(Point a, Point b, Point c) {
        this.vertexA = new Point(a);
        this.vertexB = new Point(b);
        this.vertexC = new Point(c);
    }

    public Triangle(Triangle t) {
        this.vertexA = new Point(t.vertexA);
        this.vertexB = new Point(t.vertexB);
        this.vertexC = new Point(t.vertexC);
    }

    public Point getP1() { return new Point(vertexA); }
    public Point getP2() { return new Point(vertexB); }
    public Point getP3() { return new Point(vertexC); }

    public void setP1(Point p) { this.vertexA = new Point(p); }
    public void setP2(Point p) { this.vertexB = new Point(p); }
    public void setP3(Point p) { this.vertexC = new Point(p); }

    public double perimeter() {
        double side1 = vertexA.distanceFrom(vertexB);
        double side2 = vertexB.distanceFrom(vertexC);
        double side3 = vertexC.distanceFrom(vertexA);
        return side1 + side2 + side3;
    }

    public double area() {
        double x1 = vertexA.getX(), y1 = vertexA.getY();
        double x2 = vertexB.getX(), y2 = vertexB.getY();
        double x3 = vertexC.getX(), y3 = vertexC.getY();
        return Math.abs(x1*(y2 - y3) + x2*(y3 - y1) + x3*(y1 - y2)) / 2.0;
    }

    public String type() {
        double d1 = vertexA.distanceFrom(vertexB);
        double d2 = vertexB.distanceFrom(vertexC);
        double d3 = vertexC.distanceFrom(vertexA);

        double tolerance = 0.000000001;
        boolean eq12 = Math.abs(d1 - d2) < tolerance;
        boolean eq23 = Math.abs(d2 - d3) < tolerance;
        boolean eq13 = Math.abs(d1 - d3) < tolerance;

        if (eq12 && eq23) return "Equilateral";
        if (eq12 || eq23 || eq13) return "Isosceles";
        return "Scalene";
    }

    @Override
    public String toString() {
        return "Triangle[" + vertexA + ", " + vertexB + ", " + vertexC + "]";
    }
}

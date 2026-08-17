public class Point {
    private double xCoord;
    private double yCoord;

    public Point() {
        this.xCoord = 0.0;
        this.yCoord = 0.0;
    }

    public Point(double x, double y) {
        this.xCoord = x;
        this.yCoord = y;
    }

    public Point(Point pt) {
        this.xCoord = pt.xCoord;
        this.yCoord = pt.yCoord;
    }

    public double getX() { return xCoord; }
    public double getY() { return yCoord; }

    public void setX(double x) { this.xCoord = x; }
    public void setY(double y) { this.yCoord = y; }

    public Point add(Point pt) {
        return new Point(this.xCoord + pt.xCoord, this.yCoord + pt.yCoord);
    }

    public Point subtract(Point pt) {
        return new Point(this.xCoord - pt.xCoord, this.yCoord - pt.yCoord);
    }

    public double distanceFrom(Point pt) {
        double deltaX = this.xCoord - pt.xCoord;
        double deltaY = this.yCoord - pt.yCoord;
        return Math.sqrt(Math.pow(deltaX, 2) + Math.pow(deltaY, 2));
    }

    @Override
    public String toString() {
        return "(" + xCoord + ", " + yCoord + ")";
    }
}

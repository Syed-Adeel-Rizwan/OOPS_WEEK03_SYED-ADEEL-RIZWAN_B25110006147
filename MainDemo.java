public class MainDemo {
    public static void main(String[] args) {
        System.out.println("Khubaib Khan - B25110006066");
        System.out.println("Testing Points and Triangles\n");

        Point pA = new Point(6, 3);
        Point pB = new Point(2, 4);

        System.out.println("Point A: " + pA);
        System.out.println("Point B: " + pB);
        
        Point added = pA.add(pB);
        Point subtracted = pA.subtract(pB);
        Point pACopy = new Point(pA);

        System.out.println("A + B = " + added);
        System.out.println("A - B = " + subtracted);
        System.out.println("Copy of A = " + pACopy);

        pACopy.setX(100);
        System.out.println("A after changing copy = " + pA);
        System.out.println("Modified Copy of A = " + pACopy);

        Triangle tri = new Triangle(new Point(0, 0), new Point(3, 0), new Point(0, 4));
        System.out.println("\nTriangle details: " + tri);
        System.out.println("Perimeter = " + tri.perimeter());
        System.out.println("Area = " + tri.area());
        System.out.println("Triangle Type = " + tri.type());
    }
}

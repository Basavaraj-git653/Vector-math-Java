public class VectorMath {
    public static void main(String[] args) {
        Vector a = new Vector(3, 4);
        Vector b = new Vector(2, 5);

        System.out.println("Vector A: " + a);
        System.out.println("Vector B: " + b);
        System.out.println("A + B: " + a.add(b));
        System.out.println("A - B: " + a.subtract(b));
        System.out.println("A x 2: " + a.scale(2));
        System.out.println("A . B: " + a.dotProduct(b));
        System.out.println("A after operations: " + a);
        System.out.println("B after operations: " + b);
    }
}

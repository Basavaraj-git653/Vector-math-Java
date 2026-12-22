/** A two-dimensional vector. Operations never change the existing objects. */
class Vector {
    private final double x;
    private final double y;

    Vector(double x, double y) {
        this.x = x;
        this.y = y;
    }

    Vector add(Vector other) {
        return new Vector(this.x + other.x, this.y + other.y);
    }

    Vector subtract(Vector other) {
        return new Vector(this.x - other.x, this.y - other.y);
    }

    Vector scale(double factor) {
        return new Vector(this.x * factor, this.y * factor);
    }

    double dotProduct(Vector other) {
        return this.x * other.x + this.y * other.y;
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}

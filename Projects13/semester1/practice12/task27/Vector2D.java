package semester1.practice12.task27;

public class Vector2D {
    private double x;
    private double y;
    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;}
    public double getX() {
        return x;}
    public double getY() {
        return y;}
    public double length() {
        return Math.sqrt(x * x + y * y);}
    @Override
    public String toString() {
        return "Vector2D(" + x + ", " + y + ")";}
}

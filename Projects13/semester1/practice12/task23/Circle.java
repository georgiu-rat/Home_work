package semester1.practice12.task23;

public class Circle extends Shape {
    private double radius;
    public Circle(String id, double radius) {
        super(id);
        this.radius = radius;
    }
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
    @Override
    public String toString() {
        return "Circle{id='" + getId() + "', radius=" + radius + "}";
    }
}

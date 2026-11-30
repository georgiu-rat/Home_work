package semester1.practice12.task23;

public class Rectangle extends Shape {
    private double width;
    private double height;
    public Rectangle(String id, double width, double height) {
        super(id);
        this.width = width;
        this.height = height;
    }
    @Override
    public double getArea() {
        return width * height;
    }
    @Override
    public String toString() {
        return "Rectangle{id='" + getId() + "', width=" + width + ", height=" + height + "}";
    }
}


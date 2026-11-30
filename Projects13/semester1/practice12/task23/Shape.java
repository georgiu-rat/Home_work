package semester1.practice12.task23;

public abstract class Shape {
    private String id;
    public Shape(String id) {
        this.id = id;
    }
    public String getId() {
        return id;
    }
    public abstract double getArea();
    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id='" + id + "'}";
    }
}

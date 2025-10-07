public abstract class Shape {
    protected Point centerPoint;
    static int count = 0;

    /**
     * Constructor.
     */
    public Shape(Point centerPoint) {
        this.centerPoint = centerPoint;
        count++;
    }

    /**
     * CenterPoint.
     */
    public abstract Point getCenterPoint();

    public abstract double getArea();
    public abstract double getPerimeter();

    public abstract String toString();
}

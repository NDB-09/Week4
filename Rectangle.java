public class Rectangle extends Shape {
    private double x;       // tọa độ góc trái trên
    private double y;
    private double width;
    private double height;

    /**
     * Constructor.
     */
    public Rectangle(Point topLeft, double width, double height) {
        super(topLeft);
        this.x = topLeft.getX();
        this.y = topLeft.getY();
        this.width = width;
        this.height = height;
    }

    /**
     * Getter.
     */
    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    /**
     * Setter.
     */
    public void setWidth(double width) {
        this.width = width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public Point getCenterPoint() {
        // tâm hình chữ nhật: (x + width/2, y + height/2)
        return new Point(x + width / 2, y + height / 2);
    }

    @Override
    public String toString() {
        return "Rectangle [top-left=(" + x + ", " + y +
                "), width=" + width +
                ", height=" + height +
                ", area=" + getArea() +
                ", perimeter=" + getPerimeter() +
                ", center=" + getCenterPoint() + "]";
    }
}

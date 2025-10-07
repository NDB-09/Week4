public class Square extends Shape {
    private double x;       // góc trái trên
    private double y;
    private double side;

    public Square(double x, double y, double side) {
        super(new Point(x + side / 2, y + side / 2)); // gọi constructor cha với tâm
        this.x = x;
        this.y = y;
        this.side = side;
    }

    public Square(Point point, int side) {
        super(point);
        this.side = side;
    }

    @Override
    public double getArea() {
        return side * side;
    }

    @Override
    public double getPerimeter() {
        return 4 * side;
    }

    @Override
    public Point getCenterPoint() {
        return new Point(x + side / 2, y + side / 2);
    }

    @Override
    public String toString() {
        return "Square [top-left=(" + x + ", " + y +
                "), side=" + side +
                ", area=" + getArea() +
                ", perimeter=" + getPerimeter() +
                ", center=" + getCenterPoint() + "]";
    }
}

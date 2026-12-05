class Rectangle implements Shape {

    private final double l;
    private final double b;

    Rectangle(double l, double b) {
        this.l = l;
        this.b = b;
    }

    @Override
    public double area() {
        return l * b;
    }
}

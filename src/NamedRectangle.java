class NamedRectangle extends NamedShape {
    private final double l;
    private final double b;

    NamedRectangle(double l, double b) {
        super("Rectangle");
        this.b = b;
        this.l = l;
    }

    @Override
    public double area() {
        return l * b;
    }
}

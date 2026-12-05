class NamedCircle extends NamedShape {
    private final double r;

    NamedCircle(double r) {
        super("Circle");
        this.r = r;
    }

    @Override
    public double area() {
        return Math.PI * r * r;
    }
}

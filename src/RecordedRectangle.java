record RecordedRectangle(double l, double b) implements Shape {
    @Override
    public double area() {
        return l * b;
    }
}

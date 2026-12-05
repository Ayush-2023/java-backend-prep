interface Shape {
    double area();

    default String describe() {
        return "Area: " + area();
    }
}

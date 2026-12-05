abstract class NamedShape implements Shape {
    private final String name;

    NamedShape(String name) {
        this.name = name;
    }

    @Override
    public String describe() {
        return name + " area: " + area();
    }
}

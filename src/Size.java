enum Size {
    SMALL, MEDIUM, LARGE;

    public static Size of(double area) {
        if (area < 10) {
            return SMALL;
        } else if (area < 50) {
            return MEDIUM;
        }
        return LARGE;
    }

    public String getLabel() {
        return switch (this) {
            case SMALL -> "tiny";
            case LARGE -> "big";
            case MEDIUM -> "okay";
        };
    }
}

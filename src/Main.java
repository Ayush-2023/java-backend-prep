
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        oneOnOneForOOPs();
    }

    private static void oneOnOneForOOPs() {
        RecordedRectangle recordedShape = new RecordedRectangle(3,4);
        List<Shape> shapes = List.of(
                new Circle(2),
                new Rectangle(3, 5),
                new NamedCircle(2),
                new NamedRectangle(2, 5),
                recordedShape);
        // index based interation
        for(int i=0;i<shapes.size();i++){
            System.out.println(shapes.get(i).describe());
        }

        // interator based interation
        for (Shape shape : shapes) {
            System.out.println(shape.describe());
        }

        System.out.println(recordedShape);
        System.out.println(recordedShape.l());
        System.out.println(recordedShape.b());
        System.out.println(recordedShape.area());
        System.out.println(recordedShape.hashCode());
        System.out.println(recordedShape.describe());

        System.out.println(new RecordedRectangle(3, 4) == new RecordedRectangle(3, 4));
        System.out.println(new RecordedRectangle(3, 4).equals(new RecordedRectangle(3, 4)));


        PaymentMethod m = PaymentMethod.CARD;
        System.out.println(m.fee(500));
        System.out.println(PaymentMethod.valueOf("UPI"));
        System.out.println(Arrays.toString(PaymentMethod.values()));

        // time of Payment
        switch (m) {
            case UPI -> System.out.println("Instant");
            case NET_BANKING, CARD -> System.out.println("Takes some Time");
        }

        for(Shape shape: shapes) {
            System.out.println(shape.describe() + " and Size: " + Size.of(shape.area()).getLabel());
        }
    }
}


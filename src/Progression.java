import java.util.Iterator;

public class Progression<T extends Number> implements Iterable<T>{
    private final T step;
    private T firstValue;
    private final int quantity;

    public Progression(T step, T firstValue, int quantity) {
        this.step = step;
        this.firstValue = firstValue;
        this.quantity = quantity;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private int count;

            @Override
            public boolean hasNext() {
                return count++ < quantity;
            }

            @Override
            public T next() {
                T value = addNumbers(firstValue, step);
                firstValue = value;
                return value;
            }
        };
    }

    @SuppressWarnings("unchecked")
    private T addNumbers(T a, T b) {
        if (a instanceof Integer) {
            return (T) Integer.valueOf(a.intValue() + b.intValue());
        }
        if (a instanceof Double) {
            return (T) Double.valueOf(a.doubleValue() + b.doubleValue());
        }

        throw new UnsupportedOperationException("Неподдерживаемый тип числа: " + a.getClass());
    }
}

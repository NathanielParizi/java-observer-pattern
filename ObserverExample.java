import java.util.*;
import java.util.function.IntConsumer;

public class ObserverExample {
    static class Prices {
        private final List<IntConsumer> listeners = new ArrayList<>();
        void subscribe(IntConsumer listener) { listeners.add(listener); }
        void unsubscribe(IntConsumer listener) { listeners.remove(listener); }

        void update(int cents) {
            for (IntConsumer listener : new ArrayList<>(listeners)) listener.accept(cents);
        }
    }

    public static void main(String[] args) throws Exception {
        Prices prices = new Prices();
        prices.subscribe(System.out::println);
        prices.update(125);
    }
}

public class PatternTest extends ObserverExample {
    public static void main(String[] args) throws Exception {
        Prices p = new Prices();
        java.util.List<Integer> seen = new java.util.ArrayList<>();
        java.util.function.IntConsumer first = seen::add;
        p.subscribe(first);
        p.subscribe(v -> seen.add(v * 2));
        p.update(4);
        p.unsubscribe(first);
        p.update(5);
        assert seen.equals(java.util.Arrays.asList(4, 8, 10));
        System.out.println("Tests passed");
    }
}

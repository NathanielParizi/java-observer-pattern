# Observer in Java

**Pattern type:** Behavioral (GoF).

Notify subscribers synchronously when a price changes. A snapshot lets listeners unsubscribe during delivery.

## Design tradeoff

The publisher can gain new subscribers independently. Slow listeners delay the publisher.

## Big O complexity

For s subscribers, delivery uses O(s) time and space plus callback work.

## Run the example and tests

```sh
javac ObserverExample.java PatternTest.java
java ObserverExample
java -ea PatternTest
```

Example output

```text
125
```

package optional.primitive;

import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.stream.IntStream;

/**
 * PrimitiveOptionalsDemo - OptionalInt, OptionalLong, OptionalDouble
 *
 * Covers:
 * 1. Creating primitive optionals
 * 2. Retrieving values
 * 3. From primitive streams
 * 4. Avoiding boxing overhead
 */
public class PrimitiveOptionalsDemo {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("    PRIMITIVE OPTIONALS DEMO");
        System.out.println("========================================\n");

        // ============================================
        // 1. OptionalInt
        // ============================================
        System.out.println("--- 1. OptionalInt ---");

        OptionalInt presentInt = OptionalInt.of(42);
        OptionalInt emptyInt = OptionalInt.empty();

        System.out.println("Present: " + presentInt);
        System.out.println("Empty:   " + emptyInt);
        System.out.println("getAsInt(): " + presentInt.getAsInt());
        System.out.println("orElse(0):  " + emptyInt.orElse(0));
        System.out.println("isPresent(): " + presentInt.isPresent());

        presentInt.ifPresent(v -> System.out.println("ifPresent: " + v));
        System.out.println();


        // ============================================
        // 2. OptionalLong
        // ============================================
        System.out.println("--- 2. OptionalLong ---");

        OptionalLong presentLong = OptionalLong.of(100L);
        OptionalLong emptyLong = OptionalLong.empty();

        System.out.println("Present: " + presentLong);
        System.out.println("getAsLong(): " + presentLong.getAsLong());
        System.out.println("orElse(0L):  " + emptyLong.orElse(0L));
        System.out.println();


        // ============================================
        // 3. OptionalDouble
        // ============================================
        System.out.println("--- 3. OptionalDouble ---");

        OptionalDouble presentDouble = OptionalDouble.of(3.14);
        OptionalDouble emptyDouble = OptionalDouble.empty();

        System.out.println("Present: " + presentDouble);
        System.out.println("getAsDouble(): " + presentDouble.getAsDouble());
        System.out.println("orElse(0.0):   " + emptyDouble.orElse(0.0));
        System.out.println();


        // ============================================
        // 4. From Primitive Streams
        // ============================================
        System.out.println("--- 4. From Primitive Streams ---");

        OptionalInt max = IntStream.of(10, 20, 30, 40, 50).max();
        System.out.println("IntStream.max(): " + max);

        OptionalInt min = IntStream.of(10, 20, 30).min();
        System.out.println("IntStream.min(): " + min);

        OptionalDouble avg = IntStream.of(10, 20, 30).average();
        System.out.println("IntStream.average(): " + avg);

        OptionalInt first = IntStream.range(1, 100).findFirst();
        System.out.println("IntStream.findFirst(): " + first);

        OptionalInt any = IntStream.range(1, 100).findAny();
        System.out.println("IntStream.findAny(): " + any + "\n");


        // ============================================
        // 5. Using Results
        // ============================================
        System.out.println("--- 5. Using Primitive Optional Results ---");

        int maxVal = IntStream.of(45, 12, 78, 3).max().orElse(0);
        System.out.println("Max with default: " + maxVal);

        double avgVal = IntStream.of(10, 20, 30).average().orElse(0.0);
        System.out.println("Average with default: " + avgVal);

        // Empty stream
        double emptyAvg = IntStream.empty().average().orElse(-1.0);
        System.out.println("Empty average with default: " + emptyAvg + "\n");


        // ============================================
        // 6. Boxing Comparison
        // ============================================
        System.out.println("--- 6. Boxing Overhead Comparison ---");
        System.out.println("Optional<Integer>  → boxes int to Integer object");
        System.out.println("OptionalInt        → stores primitive int directly");
        System.out.println("Use OptionalInt/Long/Double for numeric values!");


        System.out.println("\n========================================");
        System.out.println("    END OF PRIMITIVE OPTIONALS DEMO");
        System.out.println("========================================");
    }
}

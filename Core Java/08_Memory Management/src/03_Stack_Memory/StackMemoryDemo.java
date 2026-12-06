/**
 * StackMemoryDemo.java
 * Demonstrates stack frames, StackOverflowError, and stack vs heap behavior.
 */
public class StackMemoryDemo {

    private static int callDepth = 0;

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              Stack Memory — Deep Dive Demo                 ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        // 1. Show stack trace (frames)
        System.out.println("🥞 PART 1: Stack Frames Demonstration");
        System.out.println("   Calling methodA() → methodB() → methodC()\n");
        methodA();

        // 2. Stack vs Heap demonstration
        System.out.println("\n📦 PART 2: Stack vs Heap — Where things live");
        demonstrateStackVsHeap();

        // 3. StackOverflowError (with safety limit)
        System.out.println("\n💥 PART 3: StackOverflowError Demo (with safety limit)");
        try {
            recursiveMethod(0);
        } catch (StackOverflowError e) {
            System.out.println("   💥 StackOverflowError caught at depth: " + callDepth);
            System.out.println("   This demonstrates the stack has a finite limit!");
        }

        // 4. Show stack trace of an exception
        System.out.println("\n🧵 PART 4: Exception Stack Trace (shows all frames)");
        try {
            throw new RuntimeException("Demo exception");
        } catch (RuntimeException e) {
            System.out.println("   Exception trace (each line = one stack frame):");
            for (StackTraceElement frame : e.getStackTrace()) {
                System.out.println("      → " + frame.getMethodName() + "() at line " + frame.getLineNumber());
            }
        }
    }

    // Method chain to show stack frames
    private static void methodA() {
        System.out.println("   Entering methodA() — Stack Frame pushed");
        printCurrentStack("methodA");
        methodB();
        System.out.println("   Exiting methodA() — Stack Frame popped");
    }

    private static void methodB() {
        System.out.println("   Entering methodB() — Stack Frame pushed");
        printCurrentStack("methodB");
        methodC();
        System.out.println("   Exiting methodB() — Stack Frame popped");
    }

    private static void methodC() {
        System.out.println("   Entering methodC() — Stack Frame pushed");
        printCurrentStack("methodC");
        System.out.println("   Exiting methodC() — Stack Frame popped");
    }

    private static void printCurrentStack(String currentMethod) {
        StackTraceElement[] stack = Thread.currentThread().getStackTrace();
        System.out.print("   Current Stack (" + currentMethod + "): [");
        // Skip getStackTrace() and printCurrentStack() frames
        for (int i = 2; i < stack.length && i < 6; i++) {
            System.out.print(stack[i].getMethodName() + "()");
            if (i < stack.length - 1 && i < 5) System.out.print(" → ");
        }
        System.out.println("]");
    }

    // Stack vs Heap demonstration
    private static void demonstrateStackVsHeap() {
        // Primitive — lives on STACK
        int primitiveVar = 42;

        // Object reference — lives on STACK
        // Object itself — lives on HEAP
        Person person = new Person("Alice", 30);

        System.out.println("   Primitive 'int primitiveVar = 42'");
        System.out.println("      → Value (42) stored directly on STACK");
        System.out.println();
        System.out.println("   Object 'Person person = new Person(...)':");
        System.out.println("      → Reference 'person' stored on STACK");
        System.out.println("      → Object data stored on HEAP");
        System.out.println();

        // Modify via method call
        modifyPrimitive(primitiveVar);
        System.out.println("   After modifyPrimitive(): primitiveVar = " + primitiveVar);
        System.out.println("      → Pass-by-value: original unchanged (stack copy)");
        System.out.println();

        modifyObject(person);
        System.out.println("   After modifyObject(): person.name = " + person.name);
        System.out.println("      → Reference copied, but object on heap modified");
    }

    private static void modifyPrimitive(int value) {
        value = 999; // Only modifies local copy on stack
    }

    private static void modifyObject(Person p) {
        p.name = "Bob"; // Modifies object on heap via reference
    }

    // Recursive method to trigger StackOverflowError
    private static void recursiveMethod(int depth) {
        callDepth = depth;
        // Safety: stop before actual crash for demo purposes
        if (depth > 10000) {
            System.out.println("   Reached safe depth limit: " + depth);
            return;
        }
        // Allocate some stack space to speed up overflow
        long[] data = new long[100];
        recursiveMethod(depth + 1);
    }

    static class Person {
        String name;
        int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
    }
}

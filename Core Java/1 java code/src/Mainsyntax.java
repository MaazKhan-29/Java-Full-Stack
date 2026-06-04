
/*
Before Java JDK 21, the main method syntax was more verbose.

Syntax:

public class First {
    public static void main(String[] args) {
        System.out.println("First Program of Java");
    }
}

Explanation:
1) "First" is a public class that can be accessed from anywhere.
2) The class name must be the same as the file name; otherwise, a compilation error occurs.
3) "main" is the entry point of the program. It is declared as public, static, and returns no value (void).
4) Output is displayed using the standard System.out.println() statement.


************* Now *************

Between Java JDK 21 and JDK 24, a new lightweight main method syntax was introduced as a preview feature.

Syntax:

void main() {
    System.out.println("****");
}

Explanation:
1) This syntax is much simpler and more lightweight than the traditional syntax.
2) It removes the need to explicitly declare a class and the public static main(String[] args) method.
3) In Java JDK 25, this lightweight main method syntax became a permanent language feature.
*/


void main (){
    System.out.println("New Light weight Syntax of Main");
}

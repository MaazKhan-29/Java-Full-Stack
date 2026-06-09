package C_controlflow;


public class B_Loops {

    public static void main(String[] args) {

        // Example 1 : for Loop
        System.out.println("For Loop:");

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        // Example 2 : while Loop
        System.out.println("\nWhile Loop:");

        int j = 1;

        while (j <= 5) {
            System.out.println(j);
            j++;
        }

        // Example 3 : do-while Loop
        System.out.println("\nDo-While Loop:");

        int k = 1;

        do {
            System.out.println(k);
            k++;
        }
        while (k <= 5);

        System.out.println("\nDo-While Loop - Case 2:");

        int z = 20;

        do {
            System.out.println(z);
            z++;
        }
        while (k <= 5);

        // Example 4 : Enhanced for-each Loop
        System.out.println("\nEnhanced For-Each Loop:");

        int[] numbers = {10, 20, 30, 40, 50};

        for (int number : numbers) {
            System.out.println(number);
        }
    }
}
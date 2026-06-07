package C_Constructor.B_Constructor_OverLoading;


/*
 * Topic: Constructor Overloading - Usage (Detailed Notes)
 * Walk-through:
 * This file creates CarClass objects using different overloaded constructors to show
 * how each call initializes a different subset of fields.
 *
 * Examples in code:
 * - Car1 uses the 4-arg constructor -> all fields populated.
 * - Car2 uses the 3-arg constructor -> Price remains default (0).
 * - Car3 uses the 2-arg constructor -> Mileage and Price remain default/null.
 * - Car4 uses the 1-arg constructor -> only Brand is set.
 *
 * Teaching points:
 * - Inspect printed output to see which fields are null or 0 — this helps internalize default values.
 * - To avoid duplicate initialization logic, prefer constructor chaining: this(...).
 */
public class CarObject {

    // main method: create several CarClass instances using different overloaded constructors
    static void main() {

        CarClass Car1 = new CarClass("BMW","Black","50 KM/L",2500000);
        Car1.DisplayInfo();


        CarClass Car2 = new CarClass("Mercedes","Red","35 Km/L");
        Car2.DisplayInfo();

        CarClass Car3 = new CarClass("Mercedes","Red");
        Car3.DisplayInfo();

        CarClass Car4 = new CarClass("Mercedes");
        Car4.DisplayInfo();


    }
}

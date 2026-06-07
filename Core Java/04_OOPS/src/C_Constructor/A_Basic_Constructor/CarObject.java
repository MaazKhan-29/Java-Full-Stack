package C_Constructor.A_Basic_Constructor;


/*
 * Topic: Basic Constructor - Usage (Detailed Notes)
 * Explanation and example walk-through:
 * This class demonstrates creating objects using the full constructor defined in CarClass.
 * When executing:
 *   CarClass Car1 = new CarClass("BMW","Black","50 KM/L",2500000);
 * the constructor runs immediately to assign Brand, Color, Mileage and Price. That ensures
 * the object is ready to use (no uninitialized state) and DisplayInfo prints meaningful values.
 *
 * Practical tips for revision:
 * - The constructor enforces required data at creation time.
 * - If you need optional fields, provide overloaded constructors or builder patterns.
 * - Avoid heavy logic in constructors; prefer simple assignments and validation.
 */
public class CarObject {

    // main method: instantiate CarClass objects and call DisplayInfo to show their state
    static void main() {

        CarClass Car1 = new CarClass("BMW","Black","50 KM/L",2500000);

        Car1.DisplayInfo();



        CarClass Car2 = new CarClass("Mercedes","Red","35 Km/L",3400000);

        Car2.DisplayInfo();
    }
}

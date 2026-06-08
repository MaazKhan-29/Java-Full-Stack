/*
 * Topic: Inheritance (Detailed Notes)
 * Explanation:
 * Inheritance allows a class (subclass/child) to reuse fields and methods from another class (superclass/parent).
 * Use the 'extends' keyword to inherit. Subclasses can add fields/methods or override parent behavior.
 *
 * Benefits:
 * - Promotes code reuse and establishes logical hierarchies.
 * - Enables polymorphism: a subclass instance can be treated as its parent type.
 * - Centralizes common behavior in parent classes for easier maintenance.
 *
 * Example mapping in these files:
 * - Vehicle is the parent class; CarClass extends Vehicle and adds HorsePower and Model fields.
 */
package F_Inheritance.B_Basic_Inheritance.Child_Class;

public class CarObject {
    static void main() {
        CarClass Car1 = new CarClass("BMW","LightBlue","46 KM/L",3600000,"199 BHP","M4 Pro Sports Edition");
        Car1.DisplayInfo();
    }
}

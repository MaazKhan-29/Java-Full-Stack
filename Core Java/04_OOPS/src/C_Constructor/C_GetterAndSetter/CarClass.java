package C_Constructor.C_GetterAndSetter;



/*
 * Topic: Getters and Setters (Encapsulation) - Detailed Notes
 * Explanation:
 * Getters and setters (accessors and mutators) provide controlled access to an object's fields.
 * Instead of exposing fields directly (public), keep them private or package-private and expose
 * public methods to read or modify them. This enables validation, lazy computation, and
 * internal invariants to be maintained.
 *
 * Why use getters/setters:
 * - Validation: setPrice(int p) can check p >= 0 before assigning.
 * - Read-only fields: provide a getter but no setter to make a field immutable after construction.
 * - Encapsulation: internal representation can change without affecting callers.
 *
 * Example in this class:
 * - getBrand() returns the Brand value stored in the object.
 * - setPrice(int Price) updates the Price; a real application could validate here.
 *
 * Revision tips:
 * - Prefer meaningful method names (getPrice, setPrice) and document expected ranges/constraints.
 * - For thread-safety or complex invariants, add synchronization or use immutable objects.
 */
public class CarClass {

    // Brand of the car (encapsulated)
    String Brand;
    // Color of the car (encapsulated)
    String Color;
    // Mileage (encapsulated)
    String Mileage;
    // Price (encapsulated)
    int Price;

    // Constructor (all fields): sets initial values for encapsulated fields
    public CarClass(String Brand, String Color, String Mileage, int Price) {
        this.Brand = Brand;
        this.Color = Color;
        this.Mileage = Mileage;
        this.Price = Price;
    }

    public CarClass(String Brand, String Color, String Mileage) {
        this.Brand = Brand;
        this.Color = Color;
        this.Mileage = Mileage;
    }

    public CarClass(String Brand, String Color) {
        this.Brand = Brand;
        this.Color = Color;
    }

    public CarClass(String Brand) {
        this.Brand = Brand;

    }

    // Getter for Brand: returns the car brand
    public String getBrand(){
        return this.Brand;
    }

    // Getter for Color: returns the car color
    public String getColor(){
        return this.Color;
    }

    // Getter for Mileage: returns mileage string
    public String getMileage(){
        return this.Mileage;
    }

    // Getter for Price: returns price integer
    public int getPrice(){
        return this.Price;
    }





    // Setter for Brand: allows updating the brand after object creation
    public void setBrand(String Brand){
        this.Brand=Brand;
    }

    // Setter for Color: allows updating the color after object creation
    public void setColor(String Color){
        this.Color=Color;
    }

    // Setter for Mileage: allows updating mileage value
    public void setMileage(String Mileage){
        this.Mileage=Mileage;
    }

    // Setter for Price: allows updating the car price
    public void setPrice(int Price){
        this.Price=Price;
    }




    // DisplayInfo: prints the current state of the object to the console
    public void DisplayInfo() {
        System.out.println(
                "\n\nCar details:" +
                        "\nBrand: " + Brand +
                        "\nColor: " + Color +
                        "\nMileage: " + Mileage +
                        "\nPrice: " + Price
        );
    }
}

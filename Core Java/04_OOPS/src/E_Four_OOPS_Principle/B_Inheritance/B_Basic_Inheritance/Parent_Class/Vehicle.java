/*
 * Topic: Inheritance (Detailed Notes)
 * Explanation:
 * A parent (superclass) provides common fields and behaviors that child (subclass) classes inherit.
 * Child classes reuse and extend parent functionality using 'extends' and may override methods.
 *
 * Benefits:
 * - Keeps shared logic in one place and reduces duplication.
 * - Supports polymorphism and clearer domain modeling.
 *
 * Example mapping in these files:
 * - Vehicle is the parent class with Brand/Color/Mileage/Price; CarClass extends Vehicle and adds Car-specific fields.
 */
package E_Four_OOPS_Principle.B_Inheritance.B_Basic_Inheritance.Parent_Class;

public class Vehicle {
    private String Brand;
    private String Color;
    private String Mileage;
    private int Price;


    // Full constructor: all fields provided
    public Vehicle(String Brand, String Color, String Mileage, int Price) {
        this.Brand = Brand;
        this.Color = Color;
        this.Mileage = Mileage;
        this.Price = Price;
    }

    // Constructor overload: price omitted
    public Vehicle(String Brand, String Color, String Mileage) {
        this.Brand = Brand;
        this.Color = Color;
        this.Mileage = Mileage;
    }

    // Constructor overload: mileage and price omitted
    public Vehicle(String Brand, String Color) {
        this.Brand = Brand;
        this.Color = Color;
    }

    // Constructor overload: only brand provided
    public Vehicle(String Brand) {
        this.Brand = Brand;

    }

    // DisplayInfo: prints current values (some may be null/default if not provided)
    public void DisplayInfo() {
        System.out.println(
                "\n\nCar details:" +
                        "\nBrand: " + Brand +
                        "\nColor: " + Color +
                        "\nMileage: " + Mileage +
                        "\nPrice: " + Price
        );
    }


    //Getter
    public String getBrand(){
        return this.Brand;
    }
    public String getColor(){
        return this.Color;
    }
    public String getMileage(){
        return this.Mileage;
    }
    public int getPrice(){
        return this.Price;
    }

    //Setter
    public void setBrand(String Brand){
        this.Brand=Brand;
    }
    public void setColor(String Color){
        this.Color=Color;
    }
    public void setMileage(String Mileage){
        this.Mileage=Mileage;
    }
    public void setPrice(int Price){
        this.Price=Price;
    }




}

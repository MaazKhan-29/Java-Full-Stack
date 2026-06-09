package E_Four_OOPS_Principle.A_Encapsulation;



public class CarClass {

    // Brand of the car (private for encapsulation)
    private String Brand;
    // Color of the car (private for encapsulation)
    private String Color;
    // Mileage information (private)
    private String Mileage;
    // Price of the car (private). Consider validating in setter to prevent negative values.
    private int Price;

    // Constructor: initializes encapsulated fields. Use this to create objects in a valid state.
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

    // Getter for Brand: returns the brand; no modification allowed here
    public String getBrand(){
        return this.Brand;
    }

    // Getter for Color: returns the color
    public String getColor(){
        return this.Color;
    }

    // Getter for Mileage: returns mileage
    public String getMileage(){
        return this.Mileage;
    }

    // Getter for Price: returns the price value
    public int getPrice(){
        return this.Price;
    }





    public void setBrand(String Brand){
        this.Brand=Brand;
    }

    public void setColor(String Color){
        this.Color=Color;
    }

    public void setMileage(String Mileage){
        this.Mileage=Mileage;
    }

    // Setter for Price: validates input before updating the encapsulated field
    public void setPrice(int Price){
        // Basic defensive check: prevent negative price values
        if (Price < 0) {
            System.out.println("Invalid price: cannot be negative. Keeping previous value.");
            return;
        }
        this.Price=Price;
    }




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

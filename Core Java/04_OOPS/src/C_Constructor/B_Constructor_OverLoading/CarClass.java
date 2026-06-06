package C_Constructor.B_Constructor_OverLoading;



public class CarClass {

    String Brand;
    String Color;
    String Mileage;
    int Price;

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

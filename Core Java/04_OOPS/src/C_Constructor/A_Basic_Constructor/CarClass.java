package C_Constructor.A_Basic_Constructor;



public class CarClass {

    String Brand;
    String Color;
    String Mileage;
    int Price;

    public CarClass(String Brand,String Color, String Mileage,int Price){
        this.Brand=Brand;
        this.Color=Color;
        this.Mileage=Mileage;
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
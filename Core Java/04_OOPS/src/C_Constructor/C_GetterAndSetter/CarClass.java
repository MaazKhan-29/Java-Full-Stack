package C_Constructor.C_GetterAndSetter;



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

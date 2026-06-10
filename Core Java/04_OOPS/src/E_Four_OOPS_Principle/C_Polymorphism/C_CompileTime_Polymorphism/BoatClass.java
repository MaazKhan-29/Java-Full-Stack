package E_Four_OOPS_Principle.C_Polymorphism.C_CompileTime_Polymorphism;

public class BoatClass {
    private String Brand;
    private String Color;
    private int Seats;

    public void start(){
        System.out.println("Boat Start");
    }

    public void drive(){
        System.out.println("Boat is Running");
    }

    public void stop(){
        System.out.println("Boat Stop");
    }

    // Constructor
    public BoatClass(String Brand, String Color,int Seats){
        this.Brand=Brand;
        this.Color=Color;
        this.Seats=Seats;
    }
    public BoatClass(String Brand, String Color){
        this.Brand=Brand;
        this.Color=Color;
    }
    public BoatClass(String Brand){
        this.Brand=Brand;
    }


    // Setter
    public void setValue(String Brand, String Color,int Seats){
        this.Brand=Brand;
        this.Color=Color;
        this.Seats=Seats;
    }
    public void setValue(String Brand, String Color){
        this.Brand=Brand;
        this.Color=Color;
    }
    public void setValue(String Brand){
        this.Brand=Brand;
    }
    public void setBrand(String Brand){
        this.Brand=Brand;
    }
    public void setColor(String Color){
        this.Color=Color;
    }
    public void setSeats(int Seats){
        this.Seats=Seats;
    }


    //Getter
    public String getBrand(){
        return this.Brand;
    }

    public String getColor(){
        return this.Color;
    }

    public int getSeats(){
        return this.Seats;
    }


    public void Displayinfo(){
        System.out.println("Boat Details: "+"\nBrand: "+Brand+"\nColor: "+Color+"\nSeats: "+Seats);
    }

    


}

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
package E_Four_OOPS_Principle.C_Polymorphism.B_RunTime_Polymorphism.Child_Class;

import E_Four_OOPS_Principle.C_Polymorphism.B_RunTime_Polymorphism.Parent_Class.Vehicle;

public class CarClass extends Vehicle {
    private String HorsePower;
    private String Model;

    public CarClass(String Brand,String Color,String Mileage,int Price,String HorsePower,String Model){
        super(Brand,Color,Mileage,Price);
        this.HorsePower=HorsePower;
        this.Model=Model;
    }

    @Override
    public void start(){
        System.out.println("Car Start");
    }

    @Override
    public void stop(){
        System.out.println("Car Stop");
    }


    @Override
    public void DisplayInfo(){
        System.out.println("Car Details: "+"\nBrand: "+super.getBrand()+"\nColor: "+super.getColor()+"\nMileage: "+super.getMileage()+"\nPrice: "+super.getPrice()+"\nHorsePower: "+this.HorsePower+"\nModel: "+this.Model);
    }


}

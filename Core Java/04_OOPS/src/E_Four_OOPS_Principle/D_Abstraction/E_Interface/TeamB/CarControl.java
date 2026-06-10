package E_Four_OOPS_Principle.D_Abstraction.E_Interface.TeamB;

public interface CarControl {

    void turnRight();
    void turnLeft();
    void applyBrakes();


    default public void accelerate(){
        System.out.println("Speed Increasing");
    }


}

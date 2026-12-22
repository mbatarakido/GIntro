public class Parent extends Car{
    private String model;
    private int numOfWheels;

    Parent(){}
    Parent(String model, int numOfWheels){
        this.model = model;
        this.numOfWheels = numOfWheels;
    }
    public void display(){
        System.out.println("in Parent class....");
    }
    public void description(){
        System.out.println("Parent class description");
    }

    @Override
    void move() {
        System.out.println("Fast Moving Car");
    }

    @Override
    public void UIInterface() {
        System.out.println("UI Interface");
        System.out.println(MyInterface.hello);
    }
}

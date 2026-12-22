
class Main extends Thread {
    public static void main(String[] args) {
        Car car = new Child();
        car.move();
        car.UIInterface();
        Main mn = new Main();
        mn.start();
    }
    public void run() {
        System.out.println("Main thread started!!!");
    }
}
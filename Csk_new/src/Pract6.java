class Bike {
    void run() {
        System.out.println("Bike is running safely");
    }
}
class Splendor extends Bike {
    @Override
    void run() {
        System.out.println("Splendor is running safely at 60km");
    }
    public static void main(String args[]) {
        Bike myBike = new Splendor();
        Bike newB = new Bike();
        myBike.run();
        newB.run();
    }
}

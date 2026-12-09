public class Main {
    public static void main(String args[]) {
        Vehicle car = new Car();
        Vehicle truck = new Truck();

        System.out.println(car.getVehicleType());
        System.out.println(truck.getVehicleType());
    }
}

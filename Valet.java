public class Valet {
    public static void main(String[] args) {
        ParkingSlots parkingSlots = new ParkingSlots(10);
    
        Car car1 = new Car("Mazda", "CX-5", 2019, "Blue");
        Car car2 = new Car("Toyota", "RAW 4", 2021, "Red");
        Car car3 = new Car("Honda", "Civic", 2020, "Black");
        Car car4 = new Car("Ford", "Mustang", 2022, "White");
       
        try {
        parkingSlots.park(car1);
        parkingSlots.park(car2);
        } catch (NoSpaceAvailableException e) {
            System.out.println(e.getMessage());
        }
    
        try {
            Car retrivedCar = parkingSlots.get(0);
            System.out.println("Retrieved car: " + retrivedCar);
            parkingSlots.get(6);
        } catch (NoCarException e) {
            System.out.println(e.getMessage());
        }
    
        try {
            Car removedCar = parkingSlots.leave(2);
            System.out.println("Removed car: " + removedCar);
            parkingSlots.leave(5);
        } catch (NoCarException e) {
            System.out.println(e.getMessage());
        }
        
    }
}



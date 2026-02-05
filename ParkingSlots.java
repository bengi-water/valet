public class ParkingSlots {
    protected Car[] slots;
    protected int capacity = 10;

    public ParkingSlots(int capacity) {
        this.capacity = capacity;
        this.slots = new Car[capacity];
    }

    public void park(Car car) throws NoSpaceAvailableException {
        for (int i = 0; i < capacity; i++) {
            if (slots[i] == null) {
                slots[i] = car;
                System.out.println("Car parked in slot " + i);
                return;
            }
        }
        throw new NoSpaceAvailableException("No space available to park the car.");
    }

    public Car get(int spot) throws NoCarException {
        if (spot < 0 || spot >= capacity || slots[spot] == null) {
            throw new NoCarException("No car found in the specified parking slot.");
        }
        return slots[spot];
    }

    public Car leave(int spot) throws NoCarException {
        if (spot < 0 || spot >= capacity || slots[spot] == null) {
            throw new NoCarException("No car found in the specified parking slot.");
        }
        Car car = slots[spot];
        slots[spot] = null;
        return car;
    }
}

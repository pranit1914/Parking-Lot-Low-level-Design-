import java.util.*;

abstract class Vehicle {

    private String vehicleName;
    private String owner;
    private String vehicleNumber;
    private Long phoneNumber;

    public Vehicle(String vehicleName,
            String owner,
            String vehicleNumber,
            Long phoneNumber) {

        this.vehicleName = vehicleName;
        this.owner = owner;
        this.vehicleNumber = vehicleNumber;
        this.phoneNumber = phoneNumber;
    }

    // getters (encapsulation)
    // public String getVehicleNumber() {
    // return vehicleNumber;
    // }

    public abstract double getParkingRate(long hours);
}

enum CarType {
    SUV, SEDAN, HATCHBACK
}

class Car extends Vehicle {

    private CarType carType;

    public Car(CarType carType,
            String vehicleName,
            String owner,
            String vehicleNumber,
            Long phoneNumber) {

        super(vehicleName, owner, vehicleNumber, phoneNumber);
        this.carType = carType;
    }

    @Override
    public double getParkingRate(long hours) {
        switch (carType) {
            case SUV:
                return 100 * hours;

            case SEDAN:
                return 70 * hours;

            default:
                return 40 * hours;
        }
    }
}

enum TruckType {
    Container, Tanker, Goods, Tipper
}

class Truck extends Vehicle {
    private TruckType truckType;

    public Truck(TruckType truckType,
            String vehicleName,
            String owner,
            String vehicleNumber,
            Long phoneNumber) {

        super(vehicleName, owner, vehicleNumber, phoneNumber);
        this.truckType = truckType;
    }

    public double getParkingRate(long hours) {
        switch (truckType) {
            case Container:
                return 250 * hours;

            case Tanker:
                return 220 * hours;

            case Goods:
                return 200 * hours;

            case Tipper:
                return 150 * hours;

            default:
                return 100 * hours;
        }
    }

}

enum BikeType {
    Superbike, noramlbike
}

class Bike extends Vehicle {
    private BikeType bikeType;

    public Bike(BikeType bikeType, String vehicleName,
            String owner,
            String vehicleNumber,
            Long phoneNumber) {
        super(vehicleName, owner, vehicleNumber, phoneNumber);
        this.bikeType = bikeType;
    }

    public double getParkingRate(long hours) {
        switch (bikeType) {
            case Superbike:
                return 70 * hours;

            case noramlbike:
                return 40 * hours;

            default:
                return 30 * hours;
        }
    }
}

class ParkingSpot {
    private int spotId;
    private boolean isOccupied;
    private Vehicle vehicle;

    public ParkingSpot(int spotId) {
        this.spotId = spotId;
        this.isOccupied = false;
        this.vehicle = null;
    }

    public boolean isAvailable() {
        return !isOccupied;
    }

    public void assignVehicle(Vehicle v) {
        this.vehicle = v;
        this.isOccupied = true;
    }

    public void removeVehicle() {
        this.vehicle = null;
        this.isOccupied = false;
    }
}

class ParkingFloor {

    private int floorNumber;
    private List<ParkingSpot> spots;

    public ParkingFloor(int floorNumber, List<ParkingSpot> spots) {
        this.floorNumber = floorNumber;
        this.spots = spots;
    }

    public ParkingSpot findAvailableSpot() {

        for (int i = 0; i < spots.size(); i++) {

            ParkingSpot spot = spots.get(i);

            if (spot.isAvailable()) {
                return spot;
            }
        }

        return null;
    }

    public boolean hasAvailableSpot() {

        for (int i = 0; i < spots.size(); i++) {
            if (spots.get(i).isAvailable()) {
                return true;
            }
        }

        return false;
    }
}

class Ticket {
    private Vehicle vehicle;
    private ParkingSpot spot;
    private long entryTime;

    public Ticket(Vehicle vehicle, ParkingSpot spot) {
        this.vehicle = vehicle;
        this.spot = spot;
        this.entryTime = System.currentTimeMillis();
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public long getEntryTime() {
        return entryTime;
    }
}

class ParkingLot {

    private List<ParkingFloor> floors;

    public ParkingLot(List<ParkingFloor> floors) {
        this.floors = floors;
    }

    public Ticket parkVehicle(Vehicle vehicle) {

        for (int i = 0; i < floors.size(); i++) {

            ParkingFloor floor = floors.get(i);

            ParkingSpot spot = floor.findAvailableSpot();

            if (spot != null) {
                spot.assignVehicle(vehicle);
                return new Ticket(vehicle, spot);
            }
        }

        throw new RuntimeException("Parking Full");
    }

    public double exitVehicle(Ticket ticket) {

        long exitTime = System.currentTimeMillis();
        long hours = (exitTime - ticket.getEntryTime()) / 3600000;

        double amount = ticket.getVehicle().getParkingRate(hours);

        ticket.getSpot().removeVehicle();

        return amount;
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // STEP 1: CREATE PARKING LOT

        List<ParkingSpot> spotsFloor1 = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            spotsFloor1.add(new ParkingSpot(i));
        }

        ParkingFloor floor1 = new ParkingFloor(1, spotsFloor1);

        List<ParkingFloor> floors = new ArrayList<>();
        floors.add(floor1);

        ParkingLot parkingLot = new ParkingLot(floors);

        // STEP 2: USER INPUT VEHICLE

        System.out.println("Enter Vehicle Type (Car/Bike/Truck): ");
        String type = sc.next();

        System.out.println("Enter Vehicle Name: ");
        String name = sc.next();

        System.out.println("Enter Owner Name: ");
        String owner = sc.next();

        System.out.println("Enter Vehicle Number: ");
        String number = sc.next();

        System.out.println("Enter Phone Number: ");
        Long phone = sc.nextLong();

        Vehicle vehicle = null;

        // STEP 3: CREATE OBJECT BASED ON TYPE

        if (type.equalsIgnoreCase("Car")) {

            System.out.println("Enter Car Type (SUV/SEDAN/HATCHBACK): ");
            String carType = sc.next();

            CarType ct = CarType.valueOf(carType.toUpperCase());

            vehicle = new Car(ct, name, owner, number, phone);

        } else if (type.equalsIgnoreCase("Truck")) {

            System.out.println("Enter Truck Type (Container/Tanker/Goods/Tipper): ");
            String truckType = sc.next();

            TruckType tt = TruckType.valueOf(truckType);

            vehicle = new Truck(tt, name, owner, number, phone);

        } else if (type.equalsIgnoreCase("Bike")) {

            System.out.println("Enter Bike Type (Superbike/normalbike): ");
            String bikeType = sc.next();

            BikeType bt = BikeType.valueOf(bikeType);

            vehicle = new Bike(bt, name, owner, number, phone);

        } else {
            System.out.println("Invalid Vehicle Type");
            return;
        }

        // STEP 4: PARK VEHICLE

        Ticket ticket = parkingLot.parkVehicle(vehicle);

        System.out.println("\n Vehicle Parked Successfully!");
        System.out.println("Ticket Generated at: " + ticket.getEntryTime());

        // STEP 5: SIMULATE EXIT
        //

        System.out.println("\nPress ENTER when exiting vehicle...");
        sc.nextLine();
        sc.nextLine();

        double amount = parkingLot.exitVehicle(ticket);

        System.out.println("\n Payment Done!");
        System.out.println("Total Amount: " + amount);
    }
}
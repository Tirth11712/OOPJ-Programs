class Vehicle {
    protected String vehicleNumber;
    protected String brand;
    protected String fuelType;
    Vehicle(String vehicleNumber, String brand, String fuelType) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.fuelType = fuelType;
    }
    void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Fuel Type: " + fuelType);
    }
}
class Car extends Vehicle {
    int numberOfSeats;
    boolean ACavailable;
    Car(String vehicleNumber, String brand, String fuelType, int numberOfSeats, boolean ACavailable) {
        super(vehicleNumber, brand, fuelType);
        this.numberOfSeats = numberOfSeats;
        this.ACavailable = ACavailable;
    }
    void displayDetails() {
        super.displayDetails();
        System.out.println("Seats: " + numberOfSeats);
        System.out.println("AC Available: " + ACavailable);
    } }
class ElectricCar extends Car {
    int batteryCapacity;
    int chargingTime;
    ElectricCar(String vehicleNumber, String brand, String fuelType, int seats, boolean ac, int batteryCapacity, int chargingTime) {
        super(vehicleNumber, brand, fuelType, seats, ac);
        this.batteryCapacity = batteryCapacity;
        this.chargingTime = chargingTime;
    }
    void displayDetails() {
        super.displayDetails();
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
        System.out.println("Charging Time: " + chargingTime + " hours");
    } }
class P4_2 {
    public static void main(String[] args) {
        Vehicle v = new Vehicle("GJ01AB1234", "Toyota", "Petrol");
        v.displayDetails();
        System.out.println();
        Car c = new Car("GJ02CD5678", "Honda", "Petrol", 5, true);
        c.displayDetails();
        System.out.println();
        ElectricCar e = new ElectricCar("GJ03EF1111", "Tesla", "Electric", 5, true, 75, 6);
        e.displayDetails();
        System.out.println();
        Vehicle v2 = new Car("GJ04GH2222", "Hyundai", "Diesel", 5, true);
        if (v2 instanceof Car) {
            Car carObj = (Car) v2;
            carObj.displayDetails();
       }  
    } 
 }


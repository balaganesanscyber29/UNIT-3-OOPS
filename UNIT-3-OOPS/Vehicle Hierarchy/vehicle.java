class Vehicle {
    String brand;

    Vehicle(String brand) {
        this.brand = brand;
    }

    void showDetails() {
        System.out.println("Vehicle details");
    }
}

class Car extends Vehicle {
    String model;
    double price;

    Car(String brand, String model, double price) {
        super(brand);
        this.model = model;
        this.price = price;
    }

    void showDetails() {
        System.out.println("Car Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: ₹" + price);
        System.out.println("Mileage: 18 km/l");
    }
}

class Bike extends Vehicle {
    String model;
    double price;

    Bike(String brand, String model, double price) {
        super(brand);
        this.model = model;
        this.price = price;
    }

    void showDetails() {
        System.out.println("Bike Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: ₹" + price);
        System.out.println("Mileage: 45 km/l");
    }
}
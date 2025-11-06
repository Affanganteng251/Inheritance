/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inheritance;

public class Kendaraan {
    public static void main(String[] args) { // NOMOR 3 LATIHAN 1 KENDARAAN
        Vehicle[] vehicles = new Vehicle[4];
        vehicles[0] = new Car("Toyota");
        vehicles[1] = new Motorcycle("Yamaha");
        vehicles[2] = new Car("Honda");
        vehicles[3] = new Motorcycle("Kawasaki");

        for (Vehicle v : vehicles) {
            v.start();
        }
    }
}

class Vehicle { // NOMOR 1 LATIHAN 1 KENDARAAN
    String brand;

    Vehicle(String brand) {
        this.brand = brand;
    }

    void start() {
        System.out.println("vehicle starts");
    }
}

class Car extends Vehicle { // NOMOR 2 LATIHAN 2 KENDARAAN
    Car(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println("Mobil " + brand +" dinyalakan pake kunci ");
    }
}

class Motorcycle extends Vehicle { // NOMOR 2 LATIHAN 1 KENDARAAN
    Motorcycle(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println("Motor " + brand + " dinyalakan pake tombol");
    }
}

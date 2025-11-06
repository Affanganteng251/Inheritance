/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inheritance;

public class Shapeabstrak {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];
        shapes[0] = new Triangle(5, 10);   
        shapes[1] = new Rectangle(4, 8);   
        shapes[2] = new Circle(7);         

        double totalArea = 0;

        System.out.println("============= Daftar Luas Bangun =========================");
        for (Shape s : shapes) {
            System.out.println(s.getFormula());
            System.out.println(s + " Luas: " + s.area());
            totalArea += s.area();
            System.out.println();
        }

        System.out.println("Total luas semua bangun: " + totalArea);
    }
}

abstract class Shape {
    abstract double area();       
    abstract String getFormula(); 
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }

    @Override
    String getFormula() {
        return "Rumus Segitiga: 1/2 x alas x tinggi";
    }

    @Override
    public String toString() {
        return "Segitiga (alas = " + base + ", tinggi = " + height + ")";
    }
}

class Rectangle extends Shape {
    double width, height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }

    @Override
    String getFormula() {
        return "Rumus Persegi Panjang: panjang x lebar";
    }

    @Override
    public String toString() {
        return "Persegi Panjang (panjang = " + width + ", lebar = " + height + ")";
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    String getFormula() {
        return "Rumus Lingkaran: phi x r x r";
    }

    @Override
    public String toString() {
        return "Lingkaran (jari-jari = " + radius + ")";
    }
}

package org.example;

public class Main {
    public static void main(String[] args) {
        GeometryFigure circle = new Circle(10);
        double area = circle.area();
        double perimeter = circle.perimeter();
        System.out.println("Circle area = " + area + " Circle perimeter = " + perimeter);
        GeometryFigure rectangle = new Rectangle(10,20);
        double area2 = rectangle.area();
        double perimeter2 = rectangle.perimeter();
        System.out.println("Rectangle area = " + area2 + " Rectangle perimeter = " + perimeter2);
        GeometryFigure triangle = new Triangle(2, 3.2, 5, 1.5);
        double area3 = triangle.area();
        double perimeter3 = triangle.perimeter();
        System.out.println("Triangle area = " + area3 + " Triangle perimeter = " + perimeter3);
        ComparingShapes comparingShapes = new ComparingShapes();
        System.out.println(comparingShapes.comparingP(circle, rectangle));
        System.out.println(comparingShapes.comparingP(triangle, rectangle));
        Parallelepiped parallelepiped = new Parallelepiped(10, 20, 5.5);
        double area4 = parallelepiped.area();
        double perimeter4 = parallelepiped.perimeter();
        System.out.println("parallelepiped arta = " + area4 + " parallelepiped perimeter = " + perimeter4);
        ComparingShapes comparingShapesParallelepiped = new ComparingShapes();
        System.out.println(comparingShapesParallelepiped.comparingP(circle, rectangle));
        Cube cube = new Cube(10);
        double area5 = cube.area();
        double perimeter5 = cube.perimeter();
        System.out.println("Cube area = " + area5 + " Cube perimeter = " + perimeter5);
        ComparingShapes comparingShapesCube = new ComparingShapes();
        System.out.println(comparingShapesCube.comparingP(parallelepiped, cube));
    }
}
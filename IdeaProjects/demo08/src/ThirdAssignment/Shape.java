package ThirdAssignment;

abstract class Shape {

    abstract void calculateArea();
}

class Triangle extends Shape{
    double base, height;

    Triangle(double base, double height){
        this.base = base;
        this.height = height;
    }

    @Override
    void calculateArea() {
        double area = 0.5 * base * height;
        System.out.println(" Area of Triangle is  " + area);
    }
}

class Square extends Shape{
    double side;

    Square(double side) {
        this.side = side;
    }

    @Override
    void calculateArea() {
        double area = side * side;
        System.out.println(" Area od square is " + area);
    }
}

class Main {
    static void main(String[] args) {
        Triangle triangle = new Triangle(12.44,15.44);
        triangle.calculateArea();

        Square square = new Square(14.55);
        square.calculateArea();
    }
}



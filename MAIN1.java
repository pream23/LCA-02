class Shapes {
    double area;

    Shapes(double radius) {
        area = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + area);
    }

    Shapes(double length, double breadth) {
        area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }

    void area(double base, double height) {
        area = 0.5 * base * height;
        System.out.println("Area of Triangle: " + area);
    }
}


class Hillstations {

    void famousfor() {
        System.out.println("Hillstation is famous for scenic beauty");
    }

    void famousfood() {
        System.out.println("Hillstation has special local food");
    }
}

class Manali extends Hillstations {

    @Override
    void famousfor() {
        System.out.println("Manali is famous for snow and mountains");
    }

    @Override
    void famousfood() {
        System.out.println("Manali famous food: Siddu");
    }
}

class Mussoorie extends Hillstations {

    @Override
    void famousfor() {
        System.out.println("Mussoorie is famous for hills and waterfalls");
    }

    @Override
    void famousfood() {
        System.out.println("Mussoorie famous food: Momos");
    }
}

class Gulmarg extends Hillstations {

    @Override
    void famousfor() {
        System.out.println("Gulmarg is famous for skiing");
    }

    @Override
    void famousfood() {
        System.out.println("Gulmarg famous food: Rogan Josh");
    }
}

public class Main {
    public static void main(String[] args) {

        System.out.println("---- Shapes Program ----");

        Shapes circle = new Shapes(5);          
        Shapes rectangle = new Shapes(4, 6);    

        Shapes triangle = new Shapes(0);         
        triangle.area(3, 4);                     

        System.out.println("\n---- Hillstations Program ----");

        Hillstations h;

        h = new Manali();
        h.famousfor();
        h.famousfood();

        h = new Mussoorie();
        h.famousfor();
        h.famousfood();

        h = new Gulmarg();
        h.famousfor();
        h.famousfood();
    }
}

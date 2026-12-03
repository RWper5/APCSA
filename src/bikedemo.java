public class bikedemo {
    public static void main(String[] args) {

        System.out.println("Creating Wheels");

        wheel w1 = new wheel(26, 40.0);
        wheel w2 = new wheel(29, 45.0);

        System.out.println(w1);
        System.out.println(w2);

        System.out.println("Wheel Getters");
        System.out.println(w1.getSize());
        System.out.println(w1.getPressure());

        System.out.println("Wheel Setters");
        w1.setSize(27);
        w1.setPressure(42.0);
        System.out.println(w1);

        System.out.println("Making Bicycles");

        bicycle b1 = new bicycle("tech", 21, w1);
        bicycle b2 = new bicycle("tech2", 18, w2);

        System.out.println(b1);
        System.out.println(b2);

        System.out.println("Bicycle Getters");

        System.out.println(b1.getBrand());
        System.out.println(b1.getGears());
        System.out.println(b1.getWheel());

        System.out.println("Bicycle Setters");

        b1.setBrand("specialized");
        b1.setGears(24);
        b1.setWheel(w2);

        System.out.println(b1);

        System.out.println("Equals Test");

        bicycle b3 = new bicycle("tech2", 18, w2);

        System.out.println(b2.equals(b3));
        System.out.println(b1.equals(b2)); 

        System.out.println("Copy Constructor Test");

        bicycle b4 = new bicycle(b2);

        b4.setBrand("cannon");

        System.out.println("Original: " + b2);
        System.out.println("Copy: " + b4);

        System.out.println("Independent Wheel Test");

        wheel w3 = new wheel(24, 35.0);

        bicycle b5 = new bicycle("shanti", 7, w3);

        w3.setSize(30);

        System.out.println("Original wheel: " + w3);
        System.out.println("Bicycle: " + b5);

        System.out.println("Static Count");

        System.out.println("Bicycles created: " +
                           bicycle.getBicycleCount());
    }
}
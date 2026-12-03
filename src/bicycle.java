public class bicycle {
    private String brand;
    private int gears;
    private wheel wheel;

    private static int bicycleCount = 0;

    public bicycle(String brand, int gears, wheel wheel) {
        this.brand = brand;
        this.gears = gears;
        this.wheel = new wheel(wheel);
        bicycleCount++;
    }

    public bicycle(bicycle other) {
        this.brand = other.brand;
        this.gears = other.gears;
        this.wheel = new wheel(other.wheel);
        bicycleCount++;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getGears() {
        return gears;
    }

    public void setGears(int gears) {
        this.gears = gears;
    }

    public wheel getWheel() {
        return new wheel(wheel);
    }

    public void setWheel(wheel wheel) {
        this.wheel = new wheel(wheel);
    }

    public static int getBicycleCount() {
        return bicycleCount;
    }

    public String toString() {
        return "Brand: " + brand +
               ", Gears: " + gears + ", " + wheel.toString();
    }

    public boolean equals(bicycle other) {
        return this.brand.equals(other.brand) &&
               this.gears == other.gears &&
               this.wheel.equals(other.wheel);
    }
}
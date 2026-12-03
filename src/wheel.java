public class wheel {
    private int size;
    private double pressure;

    public wheel(int size, double pressure) {
        this.size = size;
        this.pressure = pressure;
    }

    public wheel(wheel other) {
        this.size = other.size;
        this.pressure = other.pressure;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public double getPressure() {
        return pressure;
    }

    public void setPressure(double pressure) {
        this.pressure = pressure;
    }

    public String toString() {
        return "Wheel Size: " + size + ", Pressure: " + pressure;
    }

    public boolean equals(wheel other) {
        return this.size == other.size && this.pressure == other.pressure;
    }
}
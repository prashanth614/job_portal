public class car {

            private int carId;
    private String brand;
    private String model;
    private String color;
    private double price;

    public car(int carId, String brand, String model, String color, double price) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.price = price;
    }

    public int getCarId() {
        return carId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public double getPrice() {
        return price;
    }

    public void displayCar() {
        System.out.println("Car ID   : " + carId);
        System.out.println("Brand    : " + brand);
        System.out.println("Model    : " + model);
        System.out.println("Color    : " + color);
        System.out.println("Price    : " + price);
        System.out.println("---------------------------");
    }
}


class Mobile {

    private String brand;
    private String model;
    private double price;

    Mobile(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getPrice() {
        return price;
    }

    public void seetPrice(double price) {
        if (price > 0) {
            this.price = price;
        }
    }

    public static void main(String[] args) {
        Mobile m1 = new Mobile("Samsung", "Galaxy S24", 450000.00);
        System.out.println("Brand Name :- " + m1.getBrand());
        System.out.println("Model Name :- " + m1.getModel());
        System.out.println("Price :- " + m1.getPrice());
    }
}

class bai9 {
    String brand;
    double speed;

    public bai9(String brand, double speed) {
        this.brand = brand;
        this.speed = speed;
    }
}

class Computer {
    String model;
    bai9 cpu;

    public Computer(String model, bai9 cpu) {
        this.model = model;
        this.cpu = cpu;
    }

    void displayInfo() {
        System.out.println(model + " - " + cpu.brand + " - " + cpu.speed);
    }
}

 

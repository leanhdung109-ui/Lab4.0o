class bai4 {
    int id;
    String name;
    double salary;

    public bai4(String name) {
        this.name = name;
        this.salary = 0;
    }

    public bai4(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary < 0 ? 0 : salary;
    }

    public void display() {
        System.out.println(id + " - " + name + " - " + salary);
    }
}


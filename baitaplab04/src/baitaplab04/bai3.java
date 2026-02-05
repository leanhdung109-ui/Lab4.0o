class bai3 {
    int id;
    String title;
    double price;

    public bai3() {
        price = 0;
    }

    public bai3(int id, String title, double price) {
        this.id = id;
        this.title = title;
        this.price = price;
    }

    public void display() {
        System.out.println(id + " - " + title + " - " + price);
    }
}


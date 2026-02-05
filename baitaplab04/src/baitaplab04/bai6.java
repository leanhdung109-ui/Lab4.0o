class bai6 {
    double width, height;

    public bai6() {
        width = height = 1;
    }

    public bai6(double side) {
        width = height = side;
    }

    public bai6(double w, double h) {
        width = w;
        height = h;
    }

    double getArea() {
        return width * height;
    }
}


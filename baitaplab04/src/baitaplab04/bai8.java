class bai8 {
    String id, name;

    public bai8(String id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Department {
    String deptName;
    bai8 employee;

    public Department(String deptName, bai8 employee) {
        this.deptName = deptName;
        this.employee = employee;
    }

    void display() {
        System.out.println("Department: " + deptName);
        System.out.println(employee.id + " - " + employee.name);
    }
}


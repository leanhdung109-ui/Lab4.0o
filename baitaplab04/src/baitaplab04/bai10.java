class bai10 {
    private String name;
    private String specialization;

    public bai10(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
    }

    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
}

class ClassRoom {
    private String className;
    private bai10 teacher;

    public ClassRoom(String className) {
        this.className = className;
    }

    public ClassRoom(String className, bai10 teacher) {
        this.className = className;
        this.teacher = teacher;
    }

    void display() {
        System.out.println("Class: " + className);
        if (teacher != null)
            System.out.println(teacher.getName() + " - " + teacher.getSpecialization());
    }
}



public class main9 {
    public static void main(String[] args) {
        bai9 cpu = new bai9("Intel", 3.2);
        Computer pc = new Computer("Dell", cpu);
        pc.displayInfo();
    }
}
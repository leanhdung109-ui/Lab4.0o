public class main2 {
    public static void main(String[] args) {
        bai2 acc = new bai2("123", "Dung", 1000);

        acc.displayInfo();
        acc.deposit(500);
        acc.displayInfo();
        acc.withdraw(300);
        acc.displayInfo();
    }
}
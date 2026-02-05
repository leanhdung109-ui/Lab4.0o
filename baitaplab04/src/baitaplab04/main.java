public class main {
    public static void main(String[] args) {
        Baitaplab04 st = new Baitaplab04();
        st.setId("SV01");
        st.setName("Dung");
        st.setScore(7.5);

        st.display();
        System.out.println("Pass: " + st.isPass());
    }
}
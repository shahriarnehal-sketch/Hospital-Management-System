public class MainApp {
    public static void main(String[] args) {
        HospitalService service = new HospitalService();
        new HospitalGUI(service);
    }
}

package sit707_week2;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Running Officeworks registration test...");
            SeleniumOperations.officeworks_registration_page();

            System.out.println("Running alternative registration test...");
            SeleniumOperations.alt_registration_page();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

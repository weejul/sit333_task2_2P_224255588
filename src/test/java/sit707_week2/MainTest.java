package sit707_week2;

import org.junit.Test;

public class MainTest {

    @Test
    public void testOfficeworksRegistration() throws Exception {
        SeleniumOperations.officeworks_registration_page();
    }

    @Test
    public void testAltRegistration() throws Exception {
        SeleniumOperations.alt_registration_page();
    }
}

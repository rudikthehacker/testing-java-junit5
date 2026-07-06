package guru.springframework.sfgpetclinic.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OwnerTest {

    @Test
    void dependentAssertions() {
        Owner owner = new Owner(1L, "John", "Doe");
        owner.setCity("New York");
        owner.setTelephone("010102484124");

        assertAll("Properties Test",
                () -> {
            assertAll("Person Properties",
                    () -> assertEquals("John", owner.getFirstName(), "First Name did not match"),
                    () -> assertEquals("Doe", owner.getLastName(), "Last name did not match"));
                },
                () -> {
            assertAll("Owner Properties",
                    () -> assertEquals("New York", owner.getCity(), "City did not match"),
                    () -> assertEquals("37360436020", owner.getTelephone(), "Phone numbers do not match"));
                });
    }
}
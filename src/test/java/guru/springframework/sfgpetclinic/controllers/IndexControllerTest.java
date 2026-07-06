package guru.springframework.sfgpetclinic.controllers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIf;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class IndexControllerTest {
    IndexController indexController;

    @BeforeEach
    void setUp() {
        indexController = new IndexController();
    }

    @EnabledIfEnvironmentVariable(named = "USER", matches = "arudo")
    @Test
    void index() {
        assertEquals("index", indexController.index());
    }

    @Test
    @DisplayName("Test exception")
    void oopsHandler() {
        assertThrows(IllegalArgumentException.class, () -> indexController.oupsHandler());
    }

    @RepeatedTest(1)
    void testTimeOut() {
        assertTimeout(Duration.ofMillis(100), () -> {
            Thread.sleep(95);

            System.out.println("I got here");
        });
    }

    @Test
    void testAssumptionIsTrue() {
        assumeTrue("GURU".equals(System.getenv("GURU_BUM_BAM")));
    }

    @Test
    void testAssumptionIsTrue1() {
        assumeTrue("GURU".equals("GURU"));
    }
}
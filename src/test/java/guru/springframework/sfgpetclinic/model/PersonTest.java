package guru.springframework.sfgpetclinic.model;

import guru.springframework.sfgpetclinic.ModelTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest implements ModelTest {
    @RepeatedTest(value = 5, name = "Repetition {currentRepetition} : {totalRepetitions}")
    void repeatedTest(){
        //todo
    }
}
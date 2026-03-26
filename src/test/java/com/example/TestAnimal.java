package com.example;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TestAnimal {

    private Animal animal;

    @BeforeEach
    void setUp() {
        animal = new Animal();
    }

    @Test
    void getFamily_ShouldReturnFamilyInfo() {
        String family = animal.getFamily();
        assertTrue(family.contains("кошачьи"));
        assertTrue(family.contains("псовые"));
    }

    @ParameterizedTest
    @CsvSource({
            "Травоядное, Трава",
            "Хищник, Животные"
    })
    void getFood_ValidKind_ShouldReturnCorrectFood(String animalKind, String expectedFirstFood) throws Exception {
        List<String> food = animal.getFood(animalKind);
        assertFalse(food.isEmpty());
        assertEquals(expectedFirstFood, food.get(0));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Насекомоядное", "Всеядное", "", " "})
    void getFood_InvalidKind_ShouldThrowException(String invalidKind) {
        Exception exception = assertThrows(Exception.class, () -> animal.getFood(invalidKind));
        assertEquals("Неизвестный вид животного, используйте значение Травоядное или Хищник", exception.getMessage());
    }
}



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
        String expected = "Существует несколько семейств: заячьи, беличьи, мышиные, кошачьи, псовые, медвежьи, куньи";
        assertEquals(expected, animal.getFamily());
    }

    @ParameterizedTest
    @CsvSource({
            "Травоядное, Трава|Различные растения",
            "Хищник, Животные|Птицы|Рыба"
    })
    void getFood_ValidKind_ShouldReturnCorrectFood(String animalKind, String expectedFoodString) throws Exception {
        List<String> expected = List.of(expectedFoodString.split("\\|"));
        List<String> actual = animal.getFood(animalKind);
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @ValueSource(strings = {"Насекомоядное", "Всеядное", "", " "})
    void getFood_InvalidKind_ShouldThrowException(String invalidKind) {
        Exception exception = assertThrows(Exception.class, () -> animal.getFood(invalidKind));
        assertEquals("Неизвестный вид животного, используйте значение Травоядное или Хищник", exception.getMessage());
    }
}



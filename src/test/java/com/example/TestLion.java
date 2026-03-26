package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TestLion {

    @Mock
    private Predator predator;

    @ParameterizedTest
    @CsvSource({
            "Самец, true",
            "Самка, false"
    })
    void lionConstructor_ShouldSetManeCorrectly(String sex, boolean expectedMane) throws Exception {
        Lion lion = new Lion(sex, predator);
        assertEquals(expectedMane, lion.doesHaveMane());
    }

    @Test
    void lionConstructor_InvalidSex_ShouldThrowException() {
        Exception exception = assertThrows(Exception.class, () -> new Lion("Неизвестно", predator));
        assertEquals("Используйте допустимые значения пола животного - Самец или Самка", exception.getMessage());
    }

    @Test
    void getKittens_ShouldReturnValueFromPredator() throws Exception {
        int expectedKittens = 3;
        Mockito.when(predator.getKittens()).thenReturn(expectedKittens);

        Lion lion = new Lion("Самец", predator);
        int actualKittens = lion.getKittens();

        assertEquals(expectedKittens, actualKittens);
        Mockito.verify(predator, Mockito.times(1)).getKittens();
    }

    @Test
    void getFood_ShouldReturnValueFromPredator() throws Exception {
        List<String> expectedFood = List.of("Мясо", "Птицы");
        Mockito.when(predator.eatMeat()).thenReturn(expectedFood);

        Lion lion = new Lion("Самец", predator);
        List<String> actualFood = lion.getFood();

        assertEquals(expectedFood, actualFood);
        Mockito.verify(predator, Mockito.times(1)).eatMeat();
    }
}



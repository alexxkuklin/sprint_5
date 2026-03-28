package com.example;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TestCat {

    @Mock
    private Feline feline;

    private Cat cat;

    @BeforeEach
    void setUp() {
        cat = new Cat(feline);
    }

    @Test
    void getSound_ShouldReturnMeow() {
        assertEquals("Мяу", cat.getSound());
    }

    @Test
    void getFood_ShouldCallEatMeatOnPredator() throws Exception {
        List<String> expectedFood = List.of("Рыба", "Мясо");
        Mockito.when(feline.eatMeat()).thenReturn(expectedFood);

        List<String> actualFood = cat.getFood();

        assertEquals(expectedFood, actualFood);
        Mockito.verify(feline, Mockito.times(1)).eatMeat();
    }
}



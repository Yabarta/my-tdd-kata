package org.example.kata;

import org.example.MultipleTranslator;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MultipleOfFiveTranslatorTest {
    static Stream<Integer> multipleOfFiveProvider() {
        return Stream.of (5,10,50,200);
    }

    @ParameterizedTest
    @MethodSource("multipleOfFiveProvider")
    void should_return_number_in_string(int number){
        MultipleTranslator translator = new MultipleTranslator();

        String result = translator.translate(number);

        assertEquals("Buzz", result);

    }
}

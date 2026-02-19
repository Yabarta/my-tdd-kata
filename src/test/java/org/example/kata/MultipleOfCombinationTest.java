package org.example.kata;

import org.example.MultipleTranslator;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MultipleOfCombinationTest {
    static Stream<Arguments> multipleOfCombinationProvider() {
        return Stream.of (
                Arguments.of(15, "FizzBuzz"),
                Arguments.of(30, "FizzBuzz"),
                Arguments.of(21, "FizzJazz"),
                Arguments.of(77, "JazzMozz"),
                Arguments.of(1155, "FizzBuzzJazzMozz")
        );
    }

    @ParameterizedTest
    @MethodSource("multipleOfCombinationProvider")
    void should_return_number_in_string(int number, String expected) {
        MultipleTranslator translator = new MultipleTranslator();

        String result = translator.translate(number);

        assertEquals(expected, result);

    }
}

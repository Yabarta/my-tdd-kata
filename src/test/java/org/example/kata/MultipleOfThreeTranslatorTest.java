package org.example.kata;

import org.example.MultipleTranslator;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class MultipleOfThreeTranslatorTest {

    static Stream<Integer> multipleOfThreeProvider() {
        return Stream.of (3,6,39,54,102);
    }

    @ParameterizedTest
    @MethodSource("multipleOfThreeProvider")
    void should_return_fizz_when_three(int number){
        MultipleTranslator translator = new MultipleTranslator();

        String result = translator.translate(number);

        assertEquals("Fizz", result);

    }

}

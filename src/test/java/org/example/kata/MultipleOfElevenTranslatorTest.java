package org.example.kata;

import org.example.MultipleTranslator;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MultipleOfElevenTranslatorTest {
    static Stream<Integer> multipleOfElevenProvider() {
        return Stream.of (11,22,121);
    }

    @ParameterizedTest
    @MethodSource("multipleOfElevenProvider")
    void should_return_number_in_string(int number){
        MultipleTranslator translator = new MultipleTranslator();

        String result = translator.translate(number);

        assertEquals("Mozz", result);

    }
}

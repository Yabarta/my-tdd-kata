package org.example.kata;

import org.example.MultipleTranslator;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OtherCasesProviderTest {
    static Stream<Integer> otherCasesProvider() {
        return Stream.of (0,1,2,13,101);
    }

    @ParameterizedTest
    @MethodSource("otherCasesProvider")
    void should_return_number_in_string(int number){
        MultipleTranslator translator = new MultipleTranslator();

        String result = translator.translate(number);

        assertEquals(String.valueOf(number), result);

    }
}

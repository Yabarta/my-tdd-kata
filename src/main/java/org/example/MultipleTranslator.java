package org.example;

import java.util.LinkedHashMap;
import java.util.Map;

public class MultipleTranslator {

    public String translate(Integer n) {
        String res = "";
        Map<Integer, String> rules = new LinkedHashMap<>();
        rules.put(3, "Fizz");
        rules.put(5, "Buzz");
        rules.put(7, "Jazz");
        rules.put(11, "Mozz");

        if(n != 0) {
            for (Integer clave : rules.keySet()) {
                if (n % clave == 0) {
                    res += rules.get(clave);
                }
            }

            if (res.isEmpty()) {
                res = String.valueOf(n);
            }
        } else {
            res = "0";
        }

        return res;
    }
}

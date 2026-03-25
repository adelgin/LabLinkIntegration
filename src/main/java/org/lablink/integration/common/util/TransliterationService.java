package org.lablink.integration.common.util;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class TransliterationService {

    private static final Map<Character, String> charMap = new HashMap<>();

    static {
        charMap.put('а', "a");  charMap.put('б', "b");  charMap.put('в', "v");
        charMap.put('г', "g");  charMap.put('д', "d");  charMap.put('е', "e");
        charMap.put('ё', "yo"); charMap.put('ж', "zh"); charMap.put('з', "z");
        charMap.put('и', "i");  charMap.put('й', "y");  charMap.put('к', "k");
        charMap.put('л', "l");  charMap.put('м', "m");  charMap.put('н', "n");
        charMap.put('о', "o");  charMap.put('п', "p");  charMap.put('р', "r");
        charMap.put('с', "s");  charMap.put('т', "t");  charMap.put('у', "u");
        charMap.put('ф', "f");  charMap.put('х', "kh"); charMap.put('ц', "ts");
        charMap.put('ч', "ch"); charMap.put('ш', "sh"); charMap.put('щ', "sch");
        charMap.put('ы', "y");  charMap.put('э', "e");  charMap.put('ю', "yu");
        charMap.put('я', "ya"); charMap.put('ь', "");   charMap.put('ъ', "");
    }

    public String transliterate(String text) {
        if (text == null || text.isEmpty()) return text;

        StringBuilder sb = new StringBuilder();
        for (char c : text.toLowerCase().toCharArray()) {
            sb.append(charMap.getOrDefault(c, String.valueOf(c)));
        }

        String result = sb.toString();
        return result.substring(0, 1).toUpperCase() + result.substring(1);
    }

    public boolean isCyrillic(String text) {
        return text != null && text.chars()
                .anyMatch(c -> Character.UnicodeBlock.of(c) == Character.UnicodeBlock.CYRILLIC);
    }
}
package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class HangulUtils {
    // 初声
    private static final char[] CHOSUNG = {
            'ㄱ', 'ㄲ', 'ㄴ', 'ㄷ', 'ㄸ', 'ㄹ', 'ㅁ', 'ㅂ', 'ㅃ', 'ㅅ',
            'ㅆ', 'ㅇ', 'ㅈ', 'ㅉ', 'ㅊ', 'ㅋ', 'ㅌ', 'ㅍ', 'ㅎ'
    };

    // 中声
    private static final char[] JUNGSUNG = {
            'ㅏ', 'ㅐ', 'ㅑ', 'ㅒ', 'ㅓ', 'ㅔ', 'ㅕ', 'ㅖ', 'ㅗ', 'ㅘ',
            'ㅙ', 'ㅚ', 'ㅛ', 'ㅜ', 'ㅝ', 'ㅞ', 'ㅟ', 'ㅠ', 'ㅡ', 'ㅢ', 'ㅣ'
    };

    // 終声
    private static final char[] JONGSUNG = {
            ' ', 'ㄱ', 'ㄲ', 'ㄳ', 'ㄴ', 'ㄵ', 'ㄶ', 'ㄷ', 'ㄹ', 'ㄺ',
            'ㄻ', 'ㄼ', 'ㄽ', 'ㄾ', 'ㄿ', 'ㅀ', 'ㅁ', 'ㅂ', 'ㅄ', 'ㅅ',
            'ㅆ', 'ㅇ', 'ㅈ', 'ㅊ', 'ㅋ', 'ㅌ', 'ㅍ', 'ㅎ'
    };

    private static final Map<Character, String> JAMO_TO_KEY = Map.ofEntries(
            // 子音
            Map.entry('ㄱ', "r"), Map.entry('ㄲ', "R"), Map.entry('ㄴ', "s"),
            Map.entry('ㄷ', "e"), Map.entry('ㄸ', "E"), Map.entry('ㄹ', "f"),
            Map.entry('ㅁ', "a"), Map.entry('ㅂ', "q"), Map.entry('ㅃ', "Q"),
            Map.entry('ㅅ', "t"), Map.entry('ㅆ', "T"), Map.entry('ㅇ', "d"),
            Map.entry('ㅈ', "w"), Map.entry('ㅉ', "W"), Map.entry('ㅊ', "c"),
            Map.entry('ㅋ', "z"), Map.entry('ㅌ', "x"), Map.entry('ㅍ', "v"),
            Map.entry('ㅎ', "g"),

            // 複合パッチム
            Map.entry('ㄳ', "rt"), Map.entry('ㄵ', "sw"), Map.entry('ㄶ', "sg"),
            Map.entry('ㄺ', "fr"), Map.entry('ㄻ', "fa"), Map.entry('ㄼ', "fq"),
            Map.entry('ㄽ', "ft"), Map.entry('ㄾ', "fx"), Map.entry('ㄿ', "fv"),
            Map.entry('ㅀ', "fg"), Map.entry('ㅄ', "qt"),

            // 母音
            Map.entry('ㅏ', "k"), Map.entry('ㅐ', "o"), Map.entry('ㅑ', "i"),
            Map.entry('ㅒ', "O"), Map.entry('ㅓ', "j"), Map.entry('ㅔ', "p"),
            Map.entry('ㅕ', "u"), Map.entry('ㅖ', "P"), Map.entry('ㅗ', "h"),
            Map.entry('ㅘ', "hk"), Map.entry('ㅙ', "ho"), Map.entry('ㅚ', "hl"),
            Map.entry('ㅛ', "y"), Map.entry('ㅜ', "n"), Map.entry('ㅝ', "nj"),
            Map.entry('ㅞ', "np"), Map.entry('ㅟ', "nl"), Map.entry('ㅠ', "b"),
            Map.entry('ㅡ', "m"), Map.entry('ㅢ', "ml"), Map.entry('ㅣ', "l")
    );

    // 1打分の情報（画面に表示する文字と、押すべき英語キーのペア）
    public record KeyStroke(String displayJamo, String keyChar) {}
    
    public static List<KeyStroke> decompose(String word) {
        List<KeyStroke> list = new ArrayList<>();

        for (char c : word.toCharArray()) {
            if(c >= 0xAC00 && c <= 0xD7A3) {
                int base = c - 0xAC00;
                int cho = base / (21 * 28);
                int jung = (base % (21 * 28)) / 28;
                int jong = base % 28;

                addStrokes(list, CHOSUNG[cho]);
                addStrokes(list, JUNGSUNG[jung]);
                if(jong > 0) {
                    addStrokes(list, JONGSUNG[jong]);
                }
                
            }
        }
        return list;
    }

    private static void addStrokes(List<KeyStroke> list, char jamo) {
        String keys = JAMO_TO_KEY.get(jamo);
        if(keys != null) {
            if(keys.length() == 1) {
                list.add(new KeyStroke(String.valueOf(jamo), keys));
            } else if (keys.length() == 2) {
                list.add(new KeyStroke(String.valueOf(jamo), keys.substring(0, 1)));
                list.add(new KeyStroke("", keys.substring(1, 2)));
            }
        }
    }
}

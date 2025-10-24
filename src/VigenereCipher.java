// VigenereCipher.java
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.Locale;

public class VigenereCipher {

    // Türkçe alfabe (29 harf) sırası ve harita
    // A B C Ç D E F G Ğ H I İ J K L M N O Ö P R S Ş T U Ü V Y Z
    public static final String ALPHABET = "ABCÇDEFGĞHIİJKLMNOÖPRSŞTUÜVYZ";
    public static final int M = ALPHABET.length(); // 29

    private static final Map<Character, Integer> charToIndex = new HashMap<>();
    private static final Map<Integer, Character> indexToChar = new HashMap<>();
    static {
        for (int i = 0; i < ALPHABET.length(); i++) {
            char c = ALPHABET.charAt(i);
            charToIndex.put(c, i);
            indexToChar.put(i, c);
        }
    }

    private static final Locale TR = new Locale("tr", "TR");

    // Sadece Türkçe alfabesindeki harfleri alır, büyük harfe çevirir
    public static String sanitize(String s) {
        if (s == null) return "";
        String upper = s.toUpperCase(TR);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < upper.length(); i++) {
            char ch = upper.charAt(i);
            if (charToIndex.containsKey(ch)) sb.append(ch);
        }
        return sb.toString();
    }

    // Key'i sanitize edip, geçerli karakterler varsa index listesi döner; yoksa boş list
    public static int[] keyToIndices(String key) {
        String k = sanitize(key);
        if (k.isEmpty()) return new int[0];
        int[] idx = new int[k.length()];
        for (int i = 0; i < k.length(); i++) {
            idx[i] = charToIndex.get(k.charAt(i));
        }
        return idx;
    }

    // Plain (serbest metin) ve key verilir (raw); çıktı şifreli metin (büyük, Türkçe harfler)
    public static String encrypt(String plain, String key) {
        String p = sanitize(plain);
        int[] keyIdx = keyToIndices(key);
        if (p.isEmpty() || keyIdx.length == 0) return "";
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < p.length(); i++) {
            int pi = charToIndex.get(p.charAt(i));
            int ki = keyIdx[i % keyIdx.length];
            int ci = (pi + ki) % M;
            out.append(indexToChar.get(ci));
        }
        return out.toString();
    }

    // Cipher ve key verilir; düz metin (plaintext) döner
    public static String decrypt(String cipher, String key) {
        String c = sanitize(cipher);
        int[] keyIdx = keyToIndices(key);
        if (c.isEmpty() || keyIdx.length == 0) return "";
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < c.length(); i++) {
            int ci = charToIndex.get(c.charAt(i));
            int ki = keyIdx[i % keyIdx.length];
            int pi = (ci - ki) % M;
            if (pi < 0) pi += M;
            out.append(indexToChar.get(pi));
        }
        return out.toString();
    }

    // Anahtar uzunluğu testi: verilen maxShift'e kadar, metni k kadar kaydır ve
    // aynı indislerdeki eşleşme sayısını döndür. Sonuç map: shift->count
    public static Map<Integer, Integer> coincidenceCounts(String cipher, int maxShift) {
        String s = sanitize(cipher);
        Map<Integer, Integer> result = new LinkedHashMap<>();
        if (s.isEmpty() || maxShift < 1) {
            return result;
        }
        int n = s.length();
        for (int k = 1; k <= maxShift; k++) {
            int cnt = 0;
            for (int i = 0; i < n - k; i++) {
                if (s.charAt(i) == s.charAt(i + k)) cnt++;
            }
            result.put(k, cnt);
        }
        return result;
    }

    // Yardımcı: char -> index (varsa) veya -1
    public static int charIndexOf(char ch) {
        Character up = Character.toUpperCase(ch);
        return charToIndex.getOrDefault(up, -1);
    }
}

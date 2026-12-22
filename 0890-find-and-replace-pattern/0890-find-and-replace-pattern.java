
import java.util.*;

class Solution {

    public List<String> findAndReplacePattern(String[] words, String pattern) {

        List<String> result = new ArrayList<>();

        for (String word : words) {

            HashMap<Character, Character> map1 = new HashMap<>();
            HashMap<Character, Character> map2 = new HashMap<>();

            boolean match = true;

            for (int i = 0; i < pattern.length(); i++) {

                char p = pattern.charAt(i);
                char w = word.charAt(i);

                // Agar pattern character pehle se mapped hai
                if (map1.containsKey(p)) {

                    // Check karo ki same word character mapped hai ya nahi
                    if (map1.get(p) != w) {
                        match = false;
                        break;
                    }
                }

                // Agar word character pehle se mapped hai
                if (map2.containsKey(w)) {

                    // Check karo ki same pattern character mapped hai ya nahi
                    if (map2.get(w) != p) {
                        match = false;
                        break;
                    }
                }

                // Dono taraf mapping store karo
                map1.put(p, w);
                map2.put(w, p);
            }

            // Agar pura word pattern follow karta hai
            if (match) {
                result.add(word);
            }
        }

        return result;
    }
}

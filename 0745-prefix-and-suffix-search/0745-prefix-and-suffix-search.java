
import java.util.*;

class WordFilter {

    private HashMap<String, Integer> map;

    public WordFilter(String[] words) {

        map = new HashMap<>();

        for (int index = 0; index < words.length; index++) {

            String word = words[index];

            // Generate all possible prefixes
            for (int i = 0; i <= word.length(); i++) {

                String prefix = word.substring(0, i);

                // Generate all possible suffixes
                for (int j = 0; j <= word.length(); j++) {

                    String suffix = word.substring(j);

                    String key = prefix + "#" + suffix;

                    // Overwrite so largest index is stored
                    map.put(key, index);
                }
            }
        }
    }

    public int f(String pref, String suff) {

        String key = pref + "#" + suff;

        return map.getOrDefault(key, -1);
    }
}

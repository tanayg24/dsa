
import java.util.*;

class Solution {
    public String longestWord(String[] words) {

        Arrays.sort(words);

        HashSet<String> set = new HashSet<>();

        String answer = "";

        for (String word : words) {

            // Single character words are valid
            if (word.length() == 1 || set.contains(
                word.substring(0, word.length() - 1)
            )) {

                set.add(word);

                // Update answer
                if (word.length() > answer.length()) {
                    answer = word;
                }
            }
        }

        return answer;
    }
}

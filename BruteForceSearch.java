import java.util.ArrayList;
import java.util.List;

public class BruteForceSearch {
    public static List<Integer> bruteForceSearch(String text, String pattern) {
        List<Integer> matches = new ArrayList<>();
        for (int i = 0; i <= text.length() - pattern.length(); i++) {
            if (text.substring(i, i + pattern.length()).equals(pattern)) {
                matches.add(i);
            }
        }
        return matches;
    }

    public static void main(String[] args) {
        String text = "ABCABDABCABEF";
        String pattern = "ABE";

        List<Integer> matches = bruteForceSearch(text, pattern);
        System.out.println("Matches: " + matches);
    }
}

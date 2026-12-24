import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LogParser {
    private static final Pattern LOG_PATTERN =
        Pattern.compile("(\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}) \\[(\\w+)] (.+)");

    public static Map<String, String> parseLogLine(String line) {
        Matcher matcher = LOG_PATTERN.matcher(line);
        if (!matcher.matches()) {
            return null;
        }
        Map<String, String> result = new HashMap<>();
        result.put("timestamp", matcher.group(1));
        result.put("level", matcher.group(2));
        result.put("message", matcher.group(3));
        return result;
    }

    public static void main(String[] args) {
        String[] testLines = {
            "2026-12-24 10:30:45 [INFO] Application started",
            "2026-12-24 11:05:12 [ERROR] Failed to connect",
            "invalid log line"
        };

        for (String line : testLines) {
            System.out.println(line);
            System.out.println("Parsed: " + parseLogLine(line));
        }
    }
}

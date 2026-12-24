public class FsmDecimal {
    enum State {
        START, INTEGER, DOT, DECIMAL, INVALID
    }

    public static boolean isValidDecimal(String s) {
        State state = State.START;
        for (char ch : s.toCharArray()) {
            switch (state) {
                case START:
                    state = Character.isDigit(ch) ? State.INTEGER : State.INVALID;
                    break;
                case INTEGER:
                    if (Character.isDigit(ch)) state = State.INTEGER;
                    else if (ch == '.') state = State.DOT;
                    else state = State.INVALID;
                    break;
                case DOT:
                    state = Character.isDigit(ch) ? State.DECIMAL : State.INVALID;
                    break;
                case DECIMAL:
                    state = Character.isDigit(ch) ? State.DECIMAL : State.INVALID;
                    break;
                default:
                    break;
            }
            if (state == State.INVALID) return false;
        }
        return state == State.DECIMAL;
    }

    public static void main(String[] args) {
        String[] testCases = {"123.45", "0.5", "123", ".45", "12.", "12.34.5", "abc", ""};

        for (String testCase : testCases) {
            System.out.println(testCase + " -> " + isValidDecimal(testCase));
        }
    }
}

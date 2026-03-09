public class Problem1 {
    static java.util.HashMap<String, Integer> users = new java.util.HashMap<>();
    static java.util.HashMap<String, Integer> attempts = new java.util.HashMap<>();

    static {
        users.put("john_doe", 1);
        users.put("admin", 2);
        users.put("user123", 3);
    }

    public static boolean checkAvailability(String username) {

        attempts.put(username, attempts.getOrDefault(username, 0) + 1);

        return !users.containsKey(username);
    }

    public static java.util.List<String> suggestAlternatives(String username) {

        java.util.List<String> suggestions = new java.util.ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            String suggestion = username + i;

            if (!users.containsKey(suggestion)) {
                suggestions.add(suggestion);
            }
        }

        suggestions.add(username.replace("_", "."));

        return suggestions;
    }

    public static String getMostAttempted() {

        String most = "";
        int max = 0;

        for (java.util.Map.Entry<String, Integer> entry : attempts.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                most = entry.getKey();
            }
        }

        return most + " (" + max + " attempts)";
    }

    public static void main(String[] args) {

        System.out.println(checkAvailability("john_doe"));
        System.out.println(checkAvailability("jane_smith"));

        System.out.println(suggestAlternatives("john_doe"));

        System.out.println(getMostAttempted());
    }
}

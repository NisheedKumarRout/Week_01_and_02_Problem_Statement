class Problem7 {

    class TrieNode {
        HashMap<Character, TrieNode> children = new HashMap<>();
        boolean isEnd = false;
        String query = null;
    }

    private TrieNode root = new TrieNode();
    private HashMap<String, Integer> frequency = new HashMap<>();

    public void addQuery(String query) {

        frequency.put(query, frequency.getOrDefault(query, 0) + 1);

        TrieNode node = root;

        for (char c : query.toCharArray()) {
            node.children.putIfAbsent(c, new TrieNode());
            node = node.children.get(c);
        }

        node.isEnd = true;
        node.query = query;
    }

    public void search(String prefix) {

        TrieNode node = root;

        for (char c : prefix.toCharArray()) {
            if (!node.children.containsKey(c)) {
                System.out.println("No suggestions found");
                return;
            }
            node = node.children.get(c);
        }

        List<String> results = new ArrayList<>();
        collect(node, results);

        results.sort((a, b) -> frequency.get(b) - frequency.get(a));

        int limit = Math.min(10, results.size());

        for (int i = 0; i < limit; i++) {
            String q = results.get(i);
            System.out.println((i + 1) + ". " + q + " (" + frequency.get(q) + " searches)");
        }
    }

    private void collect(TrieNode node, List<String> results) {

        if (node.isEnd) {
            results.add(node.query);
        }

        for (TrieNode child : node.children.values()) {
            collect(child, results);
        }
    }

    public void updateFrequency(String query) {
        frequency.put(query, frequency.getOrDefault(query, 0) + 1);
        System.out.println(query + " → Frequency: " + frequency.get(query));
    }
}
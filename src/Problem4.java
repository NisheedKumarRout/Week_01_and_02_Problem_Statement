class Problem4 {

    private HashMap<String, HashSet<String>> nGramIndex = new HashMap<>();
    private int n = 5;

    public void analyzeDocument(String documentId, String text) {

        String[] words = text.split(" ");
        HashSet<String> documentNGrams = new HashSet<>();

        for (int i = 0; i <= words.length - n; i++) {

            StringBuilder gram = new StringBuilder();

            for (int j = 0; j < n; j++) {
                gram.append(words[i + j]).append(" ");
            }

            String nGram = gram.toString().trim();
            documentNGrams.add(nGram);

            nGramIndex.putIfAbsent(nGram, new HashSet<>());
            nGramIndex.get(nGram).add(documentId);
        }

        System.out.println("Extracted " + documentNGrams.size() + " n-grams");

        HashMap<String, Integer> matchCount = new HashMap<>();

        for (String gram : documentNGrams) {
            HashSet<String> docs = nGramIndex.get(gram);

            if (docs != null) {
                for (String doc : docs) {
                    if (!doc.equals(documentId)) {
                        matchCount.put(doc, matchCount.getOrDefault(doc, 0) + 1);
                    }
                }
            }
        }

        for (String doc : matchCount.keySet()) {
            int matches = matchCount.get(doc);
            double similarity = (matches * 100.0) / documentNGrams.size();

            System.out.println("Found " + matches + " matching n-grams with " + doc);
            System.out.println("Similarity: " + similarity + "%");

            if (similarity > 60) {
                System.out.println("PLAGIARISM DETECTED");
            } else if (similarity > 10) {
                System.out.println("Suspicious similarity");
            }
        }
    }
}
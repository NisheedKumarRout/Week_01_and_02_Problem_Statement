class Problem10 {

    private int L1_CAPACITY = 10000;
    private int L2_CAPACITY = 100000;

    private LinkedHashMap<String, String> L1;
    private LinkedHashMap<String, String> L2;

    private HashMap<String, Integer> accessCount = new HashMap<>();

    private int L1Hits = 0;
    private int L2Hits = 0;
    private int L3Hits = 0;

    public Problem10() {

        L1 = new LinkedHashMap<String, String>(L1_CAPACITY, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
                return size() > L1_CAPACITY;
            }
        };

        L2 = new LinkedHashMap<String, String>(L2_CAPACITY, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
                return size() > L2_CAPACITY;
            }
        };
    }

    public void getVideo(String videoId) {

        long start = System.currentTimeMillis();

        if (L1.containsKey(videoId)) {
            L1Hits++;
            System.out.println("L1 Cache HIT (0.5ms)");
            return;
        }

        if (L2.containsKey(videoId)) {
            L2Hits++;
            System.out.println("L1 Cache MISS");
            System.out.println("L2 Cache HIT (5ms)");

            promoteToL1(videoId, L2.get(videoId));
            updateAccess(videoId);
            return;
        }

        L3Hits++;
        System.out.println("L1 Cache MISS");
        System.out.println("L2 Cache MISS");
        System.out.println("L3 Database HIT (150ms)");

        String videoData = "VideoData:" + videoId;

        L2.put(videoId, videoData);
        updateAccess(videoId);
    }

    private void promoteToL1(String videoId, String data) {
        L1.put(videoId, data);
        System.out.println("Promoted to L1");
    }

    private void updateAccess(String videoId) {
        accessCount.put(videoId, accessCount.getOrDefault(videoId, 0) + 1);
    }

    public void invalidateCache(String videoId) {
        L1.remove(videoId);
        L2.remove(videoId);
        System.out.println("Cache invalidated for " + videoId);
    }

    public void getStatistics() {

        int total = L1Hits + L2Hits + L3Hits;

        double L1Rate = total == 0 ? 0 : (L1Hits * 100.0 / total);
        double L2Rate = total == 0 ? 0 : (L2Hits * 100.0 / total);
        double L3Rate = total == 0 ? 0 : (L3Hits * 100.0 / total);

        System.out.println("L1: Hit Rate " + String.format("%.2f", L1Rate) + "% Avg Time: 0.5ms");
        System.out.println("L2: Hit Rate " + String.format("%.2f", L2Rate) + "% Avg Time: 5ms");
        System.out.println("L3: Hit Rate " + String.format("%.2f", L3Rate) + "% Avg Time: 150ms");

        double overall = ((L1Hits + L2Hits) * 100.0 / total);
        System.out.println("Overall Hit Rate: " + String.format("%.2f", overall) + "%");
    }
}
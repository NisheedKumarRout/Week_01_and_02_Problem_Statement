class Problem5 {

    private HashMap<String, Integer> pageViews = new HashMap<>();
    private HashMap<String, HashSet<String>> uniqueVisitors = new HashMap<>();
    private HashMap<String, Integer> trafficSources = new HashMap<>();

    private long lastDashboardUpdate = System.currentTimeMillis();

    public void processEvent(String url, String userId, String source) {

        pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);

        uniqueVisitors.putIfAbsent(url, new HashSet<>());
        uniqueVisitors.get(url).add(userId);

        trafficSources.put(source, trafficSources.getOrDefault(source, 0) + 1);

        long currentTime = System.currentTimeMillis();
        if (currentTime - lastDashboardUpdate >= 5000) {
            getDashboard();
            lastDashboardUpdate = currentTime;
        }
    }

    public void getDashboard() {

        System.out.println("Top Pages:");

        List<Map.Entry<String, Integer>> pages = new ArrayList<>(pageViews.entrySet());

        pages.sort((a, b) -> b.getValue() - a.getValue());

        int limit = Math.min(10, pages.size());

        for (int i = 0; i < limit; i++) {
            String url = pages.get(i).getKey();
            int views = pages.get(i).getValue();
            int unique = uniqueVisitors.get(url).size();

            System.out.println((i + 1) + ". " + url + " - " + views + " views (" + unique + " unique)");
        }

        System.out.println("Traffic Sources:");
        for (String source : trafficSources.keySet()) {
            System.out.println(source + " → " + trafficSources.get(source));
        }
    }
}
class Problem6 {

    class TokenBucket {
        int tokens;
        int maxTokens;
        long lastRefillTime;

        TokenBucket(int maxTokens) {
            this.maxTokens = maxTokens;
            this.tokens = maxTokens;
            this.lastRefillTime = System.currentTimeMillis();
        }
    }

    private HashMap<String, TokenBucket> clients = new HashMap<>();
    private int limitPerHour = 1000;
    private long window = 3600000;

    public synchronized void checkRateLimit(String clientId) {

        TokenBucket bucket = clients.get(clientId);

        if (bucket == null) {
            bucket = new TokenBucket(limitPerHour);
            clients.put(clientId, bucket);
        }

        long currentTime = System.currentTimeMillis();

        if (currentTime - bucket.lastRefillTime >= window) {
            bucket.tokens = bucket.maxTokens;
            bucket.lastRefillTime = currentTime;
        }

        if (bucket.tokens > 0) {
            bucket.tokens--;
            System.out.println("Allowed (" + bucket.tokens + " requests remaining)");
        } else {
            long retry = (window - (currentTime - bucket.lastRefillTime)) / 1000;
            System.out.println("Denied (0 requests remaining, retry after " + retry + "s)");
        }
    }

    public void getRateLimitStatus(String clientId) {

        TokenBucket bucket = clients.get(clientId);

        if (bucket == null) {
            System.out.println("No requests yet for this client");
            return;
        }

        int used = bucket.maxTokens - bucket.tokens;

        System.out.println("{used: " + used +
                ", limit: " + bucket.maxTokens +
                ", reset_in_seconds: " +
                ((window - (System.currentTimeMillis() - bucket.lastRefillTime)) / 1000) + "}");
    }
}
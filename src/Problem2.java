
    class Problem2 {

        private HashMap<String, Integer> stock = new HashMap<>();
        private LinkedHashMap<Integer, String> waitingList = new LinkedHashMap<>();

        public Problem2() {
            stock.put("IPHONE15_256GB", 100);
        }

        public void checkStock(String productId) {
            int count = stock.getOrDefault(productId, 0);
            System.out.println(productId + " → " + count + " units available");
        }

        public synchronized void purchaseItem(String productId, int userId) {

            int count = stock.getOrDefault(productId, 0);

            if (count > 0) {
                stock.put(productId, count - 1);
                System.out.println("Success, " + (count - 1) + " units remaining");
            } else {
                waitingList.put(userId, productId);
                System.out.println("Added to waiting list, position #" + waitingList.size());
            }
        }
    }


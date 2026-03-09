class Problem9 {

    class Transaction {
        int id;
        int amount;
        String merchant;
        String account;
        long time;

        Transaction(int id, int amount, String merchant, String account, long time) {
            this.id = id;
            this.amount = amount;
            this.merchant = merchant;
            this.account = account;
            this.time = time;
        }
    }

    private List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(int id, int amount, String merchant, String account) {
        transactions.add(new Transaction(id, amount, merchant, account, System.currentTimeMillis()));
    }

    public void findTwoSum(int target) {

        HashMap<Integer, Transaction> map = new HashMap<>();

        for (Transaction t : transactions) {
            int complement = target - t.amount;

            if (map.containsKey(complement)) {
                Transaction other = map.get(complement);
                System.out.println("Pair Found → (" + other.id + ", " + t.id + ")");
                return;
            }

            map.put(t.amount, t);
        }

        System.out.println("No pair found");
    }

    public void findTwoSumWithinHour(int target) {

        HashMap<Integer, Transaction> map = new HashMap<>();
        long oneHour = 3600000;

        for (Transaction t : transactions) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {
                Transaction other = map.get(complement);

                if (Math.abs(t.time - other.time) <= oneHour) {
                    System.out.println("Pair within 1 hour → (" + other.id + ", " + t.id + ")");
                    return;
                }
            }

            map.put(t.amount, t);
        }

        System.out.println("No valid pair within time window");
    }

    public void detectDuplicates() {

        HashMap<String, List<Transaction>> map = new HashMap<>();

        for (Transaction t : transactions) {

            String key = t.amount + "-" + t.merchant;

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(t);
        }

        for (String key : map.keySet()) {

            List<Transaction> list = map.get(key);

            if (list.size() > 1) {
                System.out.print("Duplicate → " + key + " Accounts: ");
                for (Transaction t : list) {
                    System.out.print(t.account + " ");
                }
                System.out.println();
            }
        }
    }

    public void findKSum(int k, int target) {
        kSumHelper(new ArrayList<>(), 0, k, target);
    }

    private void kSumHelper(List<Transaction> current, int start, int k, int target) {

        if (k == 0 && target == 0) {
            System.out.print("K-Sum Found → ");
            for (Transaction t : current) {
                System.out.print(t.id + " ");
            }
            System.out.println();
            return;
        }

        if (k == 0 || start >= transactions.size())
            return;

        for (int i = start; i < transactions.size(); i++) {

            Transaction t = transactions.get(i);

            current.add(t);
            kSumHelper(current, i + 1, k - 1, target - t.amount);
            current.remove(current.size() - 1);
        }
    }
}
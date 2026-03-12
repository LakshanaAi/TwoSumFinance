import java.util.*;

/**
 * UseCase3DuplicatePaymentDetection
 * Detects duplicate payments with same amount and merchant
 * but from different accounts.
 */

class Transaction {

    int id;
    int amount;
    String merchant;
    String account;

    public Transaction(int id, int amount, String merchant, String account) {
        this.id = id;
        this.amount = amount;
        this.merchant = merchant;
        this.account = account;
    }
}

public class  TwoSumFinance{

    public static void detectDuplicates(List<Transaction> transactions) {

        // key = amount + merchant
        HashMap<String, List<String>> map = new HashMap<>();

        for (Transaction t : transactions) {

            String key = t.amount + "-" + t.merchant;

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(t.account);
        }

        System.out.println("Duplicate Payment Analysis:");

        for (String key : map.keySet()) {

            List<String> accounts = map.get(key);

            if (accounts.size() > 1) {

                String[] parts = key.split("-");

                System.out.println("Amount: " + parts[0] +
                        ", Merchant: " + parts[1] +
                        ", Accounts: " + accounts);
            }
        }
    }

    public static void main(String[] args) {

        List<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction(1, 500, "StoreA", "acc1"));
        transactions.add(new Transaction(2, 300, "StoreB", "acc2"));
        transactions.add(new Transaction(3, 500, "StoreA", "acc3")); // duplicate
        transactions.add(new Transaction(4, 200, "StoreC", "acc4"));

        detectDuplicates(transactions);
    }
}



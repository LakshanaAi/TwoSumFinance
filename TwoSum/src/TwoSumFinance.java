import java.util.*;

/**
 * UseCase1FraudTwoSumDetection
 * Detects transaction pairs that sum to a suspicious target amount.
 */

class Transaction {

    int id;
    int amount;
    String merchant;
    String time;

    public Transaction(int id, int amount, String merchant, String time) {
        this.id = id;
        this.amount = amount;
        this.merchant = merchant;
        this.time = time;
    }
}

public class TwoSumFinance {

    // Classic Two-Sum using HashMap
    public static void TwoSumFinance(List<Transaction> transactions, int target) {

        HashMap<Integer, Transaction> map = new HashMap<>();

        for (Transaction t : transactions) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {

                Transaction other = map.get(complement);

                System.out.println("Fraud Pair Found:");
                System.out.println("(id:" + other.id + ", amount:" + other.amount + ") + "
                        + "(id:" + t.id + ", amount:" + t.amount + ") = " + target);

                return;
            }

            map.put(t.amount, t);
        }

        System.out.println("No suspicious transaction pair found.");
    }

    public static void main(String[] args) {

        List<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction(1, 500, "Store A", "10:00"));
        transactions.add(new Transaction(2, 300, "Store B", "10:15"));
        transactions.add(new Transaction(3, 200, "Store C", "10:30"));

        int target = 500;

        TwoSumFinance(transactions, target);
    }
}

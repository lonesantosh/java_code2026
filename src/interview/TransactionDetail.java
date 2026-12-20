package interview;

import java.util.*;
import java.util.stream.Collectors;

class Transaction {
    String transactionId;
    String userId;
    int amount;
    String type;

    Transaction(String transactionId, String userId, int amount, String type) {
        this.transactionId = transactionId;
        this.userId = userId;
        this.amount = amount;
        this.type = type;
    }
}

public class TransactionDetail {
    static void main(String[] args) {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("T1", "U1", 100, "CREDIT"),
                new Transaction("T2", "U1", 40, "DEBIT"),
                new Transaction("T3", "U2", 200, "CREDIT"),
                new Transaction("T1", "U1", 100, "CREDIT"),
                new Transaction("T4", "U2", 50, "DEBIT"),
                new Transaction("T5", "U1", 60, "CREDIT")
        );
        System.out.println("Calculate each user’s net balance from a list of transactions. Ignore duplicate transaction IDs.");
    //   expected {U1=120, U2=150}
        Set<String> processedIds = new HashSet<>();
        Map<String, Integer> balanceMap =
                transactions.stream()
                        .filter(t -> processedIds.add(t.transactionId))
                        .collect(Collectors.groupingBy(t -> t.userId,
                                Collectors.summingInt(t ->
                                        t.type.equals("CREDIT") ? t.amount : -t.amount)
                        ));

        System.out.println(balanceMap);
    }
}

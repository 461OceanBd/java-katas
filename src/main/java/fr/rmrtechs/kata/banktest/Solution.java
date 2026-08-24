package fr.rmrtechs.kata.banktest;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class Solution {

    public Map<Long, BigDecimal> calculateBalances(
            List<Transaction> transactions
    ) {

        // Déduplique par id en O(n) avant le traitement si besoin
        List<Transaction> unique = new java.util.ArrayList<>(
                transactions.stream()
                        .collect(Collectors.toMap(
                                Transaction::getId,
                                t -> t,
                                (existing, duplicate) -> existing // garde le premier
                        ))
                        .values()
        );



        Map<Long, BigDecimal> balances = new HashMap<>();
        for (Transaction transaction : unique) {
            if (!TransactionStatus.COMPLETED.equals(transaction.getStatus())) {
                continue;
            }

            BigDecimal delta = TransactionType.WITHDRAWAL.equals(transaction.getType())
                    ? transaction.getAmount().negate()
                    : transaction.getAmount();

            balances.put(
                    transaction.getAccountId(),
                    balances.getOrDefault(transaction.getAccountId(), BigDecimal.ZERO).add(delta)
            );


        }
        return balances;
    }

}


class Transaction {
    private Long id;
    private Long accountId;
    private BigDecimal amount;
    private TransactionType type;
    private TransactionStatus status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Transaction that = (Transaction) o;
        return Objects.equals(id, that.id) && Objects.equals(accountId, that.accountId) && Objects.equals(amount, that.amount) && type == that.type && status == that.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, accountId, amount, type, status);
    }

    // constructor + getters
}

enum TransactionType {
    DEPOSIT,
    WITHDRAWAL
}

enum TransactionStatus {
    COMPLETED,
    PENDING,
    FAILED
}
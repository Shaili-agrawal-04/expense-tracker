package com.expensetracker.expensetrackerbackend.service;

import com.expensetracker.expensetrackerbackend.entity.CategoryType;
import com.expensetracker.expensetrackerbackend.entity.Transaction;
import com.expensetracker.expensetrackerbackend.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    private final TransactionRepository transactionRepository;

    public DashboardService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public Map<String, Object> getDashboardSummary(Long userId) {

        List<Transaction> transactions =
                transactionRepository.findByUserId(userId);

        BigDecimal totalIncome = BigDecimal.ZERO;
        BigDecimal totalExpenses = BigDecimal.ZERO;

        for (Transaction transaction : transactions) {

            if (transaction.getCategory().getType() == CategoryType.INCOME) {
                totalIncome = totalIncome.add(transaction.getAmount());
            } else {
                totalExpenses = totalExpenses.add(transaction.getAmount());
            }
        }

        BigDecimal balance = totalIncome.subtract(totalExpenses);

        List<Transaction> recentTransactions = transactions.stream()
                .sorted(Comparator.comparing(
                        Transaction::getTransactionDate,
                        Comparator.nullsLast(Comparator.reverseOrder())))
                .limit(5)
                .toList();

        Map<String, Object> summary = new HashMap<>();

        summary.put("totalIncome", totalIncome);
        summary.put("totalExpenses", totalExpenses);
        summary.put("balance", balance);
        summary.put("recentTransactions", recentTransactions);

        return summary;
    }
}

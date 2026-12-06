package com.expensetracker.expensetrackerbackend.service;
import com.expensetracker.expensetrackerbackend.entity.Category;
import com.expensetracker.expensetrackerbackend.entity.CategoryType;
import com.expensetracker.expensetrackerbackend.entity.Transaction;
import com.expensetracker.expensetrackerbackend.repository.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private TransactionService transactionService;

    @Test
    void saveTransactionTest() {

        Transaction transaction = new Transaction();
        transaction.setAmount(new BigDecimal("500"));

        when(transactionRepository.save(transaction))
                .thenReturn(transaction);

        Transaction result =
                transactionService.saveTransaction(transaction);

        assertEquals(new BigDecimal("500"), result.getAmount());

        verify(transactionRepository).save(transaction);
    }
    @Test
    void getAllTransactionsTest() {

        Transaction transaction = new Transaction();
        transaction.setAmount(new BigDecimal("750"));

        when(transactionRepository.findAll())
                .thenReturn(java.util.List.of(transaction));

        java.util.List<Transaction> result =
                transactionService.getAllTransactions();

        assertEquals(1, result.size());
        assertEquals(new BigDecimal("750"), result.get(0).getAmount());

        verify(transactionRepository).findAll();
    }
    @Test
    void deleteTransactionTest() {

        Long transactionId = 1L;

        transactionService.deleteTransaction(transactionId);

        verify(transactionRepository).deleteById(transactionId);
    }
    @Test
    void updateTransactionTest() {

        Long transactionId = 1L;

        Category category = new Category();
        category.setName("Food");
        category.setType(CategoryType.EXPENSE);

        Transaction existingTransaction = new Transaction();

        Transaction updatedTransaction = new Transaction();
        updatedTransaction.setAmount(new BigDecimal("1200"));
        updatedTransaction.setDescription("Updated expense");
        updatedTransaction.setCategory(category);
        updatedTransaction.setTransactionDate(
                java.time.LocalDate.of(2026, 12, 6));

        when(transactionRepository.findById(transactionId))
                .thenReturn(java.util.Optional.of(existingTransaction));

        when(transactionRepository.save(existingTransaction))
                .thenReturn(existingTransaction);

        Transaction result = transactionService.updateTransaction(
                transactionId, updatedTransaction);

        assertEquals(new BigDecimal("1200"), result.getAmount());
        assertEquals("Updated expense", result.getDescription());
        assertEquals(category, result.getCategory());
        assertEquals(
                java.time.LocalDate.of(2026, 12, 6),
                result.getTransactionDate());

        verify(transactionRepository).findById(transactionId);
        verify(transactionRepository).save(existingTransaction);
    }
    @Test
    void updateTransactionNotFoundTest() {

        Long transactionId = 99L;

        when(transactionRepository.findById(transactionId))
                .thenReturn(java.util.Optional.empty());

        RuntimeException exception =
                org.junit.jupiter.api.Assertions.assertThrows(
                        RuntimeException.class,
                        () -> transactionService.updateTransaction(
                                transactionId, new Transaction())
                );

        assertEquals("Transaction not found", exception.getMessage());

        verify(transactionRepository).findById(transactionId);
        verify(transactionRepository, never()).save(any(Transaction.class));
    }
    @Test
    void getAllTransactionsWhenEmptyTest() {

        when(transactionRepository.findAll())
                .thenReturn(java.util.Collections.emptyList());

        java.util.List<Transaction> result =
                transactionService.getAllTransactions();

        assertEquals(0, result.size());

        verify(transactionRepository).findAll();
    }
}
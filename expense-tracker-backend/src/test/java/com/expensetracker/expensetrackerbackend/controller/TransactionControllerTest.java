package com.expensetracker.expensetrackerbackend.controller;

import com.expensetracker.expensetrackerbackend.entity.Transaction;
import com.expensetracker.expensetrackerbackend.service.TransactionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TransactionController.class)
class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TransactionService transactionService;

    @Test
    void getAllTransactionsTest() throws Exception {

        when(transactionService.getAllTransactions())
                .thenReturn(java.util.Collections.emptyList());

        mockMvc.perform(get("/api/transactions"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));

        verify(transactionService).getAllTransactions();
    }
    @Test
    void createTransactionTest() throws Exception {

        when(transactionService.saveTransaction(any(Transaction.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        mockMvc.perform(post("/api/transactions")
                        .contentType("application/json")
                        .content("""
                            {
                                "amount": 500,
                                "description": "Test expense"
                            }
                            """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.amount").value(500))
                .andExpect(jsonPath("$.description").value("Test expense"));

        verify(transactionService).saveTransaction(any(Transaction.class));
    }
    @Test
    void deleteTransactionTest() throws Exception {

        doNothing().when(transactionService).deleteTransaction(1L);

        mockMvc.perform(delete("/api/transactions/1"))
                .andExpect(status().isOk());

        verify(transactionService).deleteTransaction(1L);
    }
    @Test
    void updateTransactionTest() throws Exception {

        when(transactionService.updateTransaction(
                eq(1L), any(Transaction.class)))
                .thenAnswer(invocation -> invocation.getArgument(1));

        mockMvc.perform(put("/api/transactions/1")
                        .contentType("application/json")
                        .content("""
                            {
                                "amount": 750,
                                "description": "Updated expense"
                            }
                            """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.amount").value(750))
                .andExpect(jsonPath("$.description").value("Updated expense"));

        verify(transactionService).updateTransaction(
                eq(1L), any(Transaction.class));
    }
    @Test
    void getAllTransactionsWhenEmptyTest() throws Exception {

        when(transactionService.getAllTransactions())
                .thenReturn(java.util.Collections.emptyList());

        mockMvc.perform(get("/api/transactions"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));

        verify(transactionService).getAllTransactions();
    }
    @Test
    void createTransactionWithInvalidJsonTest() throws Exception {

        mockMvc.perform(post("/api/transactions")
                        .contentType("application/json")
                        .content("{ invalid json"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(transactionService);
    }
    @Test
    void updateTransactionWithInvalidJsonTest() throws Exception {

        mockMvc.perform(put("/api/transactions/1")
                        .contentType("application/json")
                        .content("{ invalid json"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(transactionService);
    }
    @Test
    void getAllTransactionsWithDataTest() throws Exception {

        Transaction transaction = new Transaction();
        transaction.setAmount(new java.math.BigDecimal("500"));
        transaction.setDescription("Food expense");

        when(transactionService.getAllTransactions())
                .thenReturn(java.util.Collections.singletonList(transaction));

        mockMvc.perform(get("/api/transactions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].amount").value(500))
                .andExpect(jsonPath("$[0].description").value("Food expense"));

        verify(transactionService).getAllTransactions();
    }
    @Test
    void createTransactionReturnsIdTest() throws Exception {

        Transaction savedTransaction = new Transaction();
        savedTransaction.setId(1L);
        savedTransaction.setAmount(new java.math.BigDecimal("500"));
        savedTransaction.setDescription("Food expense");

        when(transactionService.saveTransaction(any(Transaction.class)))
                .thenReturn(savedTransaction);

        mockMvc.perform(post("/api/transactions")
                        .contentType("application/json")
                        .content("""
                            {
                                "amount": 500,
                                "description": "Food expense"
                            }
                            """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.amount").value(500));
    }
}
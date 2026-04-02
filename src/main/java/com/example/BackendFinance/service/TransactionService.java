package com.example.BackendFinance.service;

import com.example.BackendFinance.entity.Account;
import com.example.BackendFinance.entity.Transaction;
import com.example.BackendFinance.repository.AccountRepository;
import com.example.BackendFinance.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public TransactionService(TransactionRepository transactionRepository, AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    @Transactional
    public Transaction createTransaction(Transaction transaction) {
        Account account = accountRepository.findById(transaction.getAccount().getId())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        // Update balance
        if ("EXPENSE".equalsIgnoreCase(transaction.getType())) {
            account.setBalance(account.getBalance().subtract(transaction.getAmount()));
        } else if ("INCOME".equalsIgnoreCase(transaction.getType())) {
            account.setBalance(account.getBalance().add(transaction.getAmount()));
        }

        accountRepository.save(account);
        return transactionRepository.save(transaction);
    }

    public List<Transaction> getAllTransactionsByAccount(Long accountId) {
        return transactionRepository.findByAccountId(accountId);
    }
}

package service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import exception.AccountNotFoundException;
import exception.InsufficientBalanceException;
import model.BankAccountModel;
import repository.BankAccountRepository;

@Service
public class BankAccountServiceImpl implements BankAccountService {

    private final BankAccountRepository repository;

    public BankAccountServiceImpl(BankAccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public BankAccountModel createAccount(BankAccountModel account) {

        if (account.getBalance() < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }

        if (account.getBalance() < 1000) {
            throw new IllegalArgumentException("Initial balance must be at least ₹1000");
        }

        account.setStatus("ACTIVE");
        return repository.save(account);
    }

    @Override
    public BankAccountModel deposit(Long id, Double amount) {

        BankAccountModel acc = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        acc.setBalance(acc.getBalance() + amount);
        acc.setLastTransactionAt(LocalDateTime.now());
        acc.setLastTransactionType("DEPOSIT");
        acc.setLastTransactionAmount(amount);

        return repository.save(acc);
    }

    @Override
    public BankAccountModel withdraw(Long id, Double amount) {

        BankAccountModel acc = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"));

        if (acc.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        acc.setBalance(acc.getBalance() - amount);
        acc.setLastTransactionAt(LocalDateTime.now());
        acc.setLastTransactionType("WITHDRAW");
        acc.setLastTransactionAmount(amount);

        return repository.save(acc);
    }

    @Override
    public Double checkBalance(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException("Account not found"))
                .getBalance();
    }
}

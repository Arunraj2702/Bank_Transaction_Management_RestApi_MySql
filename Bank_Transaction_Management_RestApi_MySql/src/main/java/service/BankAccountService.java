package service;

import model.BankAccountModel;

public interface BankAccountService {

    BankAccountModel createAccount(BankAccountModel account);
    BankAccountModel deposit(Long id, Double amount);
    BankAccountModel withdraw(Long id, Double amount);
    Double checkBalance(Long id);
}

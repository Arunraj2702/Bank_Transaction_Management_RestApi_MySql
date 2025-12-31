package controller;

import org.springframework.web.bind.annotation.*;

import model.BankAccountModel;
import service.BankAccountService;

@RestController
@RequestMapping("/accounts")
public class BankAccountController {

    private final BankAccountService service;

    public BankAccountController(BankAccountService service) {
        this.service = service;
    }

    @PostMapping
    public BankAccountModel create(@RequestBody BankAccountModel account) {
        return service.createAccount(account);
    }

    @PutMapping("/{id}/deposit/{amount}")
    public BankAccountModel deposit(@PathVariable Long id,
                                    @PathVariable Double amount) {
        return service.deposit(id, amount);
    }

    @PutMapping("/{id}/withdraw/{amount}")
    public BankAccountModel withdraw(@PathVariable Long id,
                                     @PathVariable Double amount) {
        return service.withdraw(id, amount);
    }

    @GetMapping("/{id}/balance")
    public Double balance(@PathVariable Long id) {
        return service.checkBalance(id);
    }
}

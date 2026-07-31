package com.example.Bankapp.Service;

import com.example.Bankapp.Model.Account;
import com.example.Bankapp.Repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {
@Autowired
    AccountRepository repo;
    public Account createaccount(Account account) {
        return repo.save(account);

    }

    public List<Account> getallaccount() {
        return repo.findAll();
    }

    public void editaccount(long accountnumber, Account account) {
        account.setAccountnumber(accountnumber);
        repo.save(account);
    }

    public void deleteaccount(long accountnumber) {
        repo.deleteById(accountnumber);
    }

    public Account depositamount(long accountnumber, double amount) {
        Optional<Account>account=repo.findById(accountnumber);
        if(account.isEmpty()) {
            throw new RuntimeException("account not found");

        }
        Account accountpresent=account.get();
        double totalbalance=accountpresent.getAccountbalance()+amount;
        accountpresent.setAccountbalance(totalbalance);
        repo.save(accountpresent);
        return accountpresent;
    }

    public Account withdrawamount(long accountnumber, double amount) {
        Optional<Account>account=repo.findById(accountnumber);
        if(account.isEmpty()) {
            throw new RuntimeException("No Amount");

        }
        Account accountpresent=account.get();
        double totalbalance=accountpresent.getAccountbalance()-amount;
        accountpresent.setAccountbalance(totalbalance);
        repo.save(accountpresent);
        return accountpresent;

    }

    public Account login(Long accountnumber, Long pin) {
        Optional<Account>account=repo.findById(accountnumber);
        if(account.isPresent()&&account.get().getPin().equals(pin)){
            return account.get();
        }
        throw new RuntimeException(("Invalid account number"));
    }

    public Account getone(long accountnumber) {
        return repo.findById(accountnumber).orElse(null);
    }
}

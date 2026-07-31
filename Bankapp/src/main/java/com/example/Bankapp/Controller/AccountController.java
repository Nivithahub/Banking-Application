package com.example.Bankapp.Controller;


import com.example.Bankapp.Model.Account;
import com.example.Bankapp.Service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
public class AccountController {
    @Autowired
    AccountService service;
    @PostMapping("/create")
    public Account createaccount(@RequestBody Account account){
        return service.createaccount(account);
    }
    @GetMapping("/getall")
    public List<Account> getallaccount(){
        return service.getallaccount();
    }
    @GetMapping("/getone/{accountnumber}")
    public Account getone(@PathVariable long accountnumber){
        return service.getone(accountnumber);

    }
    @PutMapping("/editaccount/{accountnumber}")
    public void editaccount(@PathVariable long accountnumber,@RequestBody Account account){
        service.editaccount(accountnumber,account);
    }
    @DeleteMapping("/deleteaccount/{accountnumber}")
    public void deleteaccount(@PathVariable long accountnumber){
        service.deleteaccount(accountnumber);
    }
    @PutMapping("/deposit/{accountnumber}/{amount}")
    public Account depositaccount(@PathVariable long accountnumber,@PathVariable double amount)throws Exception{
        Account account=service.depositamount(accountnumber,amount);
        return(account);

    }
    @PutMapping("/withdraw/{accountnumber}/{amount}")
    public Account withdrawamount(@PathVariable long accountnumber,@PathVariable double amount)throws Exception{
        Account account=service.withdrawamount(accountnumber,amount);
        return(account);

    }
    @PostMapping("/login")
    public Account login(@RequestBody Account loginrequest){
        return service.login(loginrequest.getAccountnumber(),loginrequest.getPin());
    }

}

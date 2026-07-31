package com.example.Bankapp.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Account {

    @Id

    private Long accountnumber;
    private Long pin;
    private String accountholdername;
    private Double accountbalance;

    public Account(){}
    public Account(Long accountnumber,Long pin,String accountholdername,Double accountbalance){
        this.accountnumber=accountnumber;
        this.pin=pin;
        this.accountholdername=accountholdername;
        this.accountbalance=accountbalance;

    }

}

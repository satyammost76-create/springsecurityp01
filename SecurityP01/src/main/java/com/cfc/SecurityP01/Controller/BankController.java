package com.cfc.SecurityP01.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class BankController {

      int bal = 10000;

    @GetMapping("/bal")
    public   int getBalence() {
        return  bal;
    }
    @PostMapping("/update")
    public  int  updateBalence(  @RequestParam String accountno,@RequestParam int num ) {
        return  bal+ num;

    }
}

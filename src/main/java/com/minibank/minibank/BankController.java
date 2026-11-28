package com.minibank.minibank;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankController {

    @GetMapping("/status")
    public String checkStatus() {
        return "MiniBank is running!";
    }
}

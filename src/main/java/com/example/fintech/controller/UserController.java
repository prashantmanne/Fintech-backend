package com.example.fintech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.fintech.bean.Deposit;
import com.example.fintech.bean.TransferRequest;
import com.example.fintech.bean.UserBean;
import com.example.fintech.bean.WithdrawalRequest;
import com.example.fintech.service.UserService;

@RestController
public class UserController {
	
@Autowired
UserService service;

@PostMapping("/api/create-user")
public String createUser(@RequestBody UserBean request) {
	return service.createUser(request);
}

@PostMapping("/api/transfer-money")
public String transferMoney(@RequestBody TransferRequest request) {
	return service.transferMoney(request);
}

@PostMapping("/api/withdraw-money")
public String withdrawMoney(@RequestBody WithdrawalRequest request) {
	return service.withdrawMoney(request);
}

@PostMapping("/api/deposit-money")
public String depositMoney(@RequestBody Deposit request) {
	return service.depositMoney(request);
}
}

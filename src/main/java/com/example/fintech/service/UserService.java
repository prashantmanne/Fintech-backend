package com.example.fintech.service;

import com.example.fintech.bean.Deposit;
import com.example.fintech.bean.TransferRequest;
import com.example.fintech.bean.UserBean;
import com.example.fintech.bean.WithdrawalRequest;

public interface UserService {

	String createUser(UserBean request);

	

	String transferMoney(TransferRequest request);



	String withdrawMoney(WithdrawalRequest request);



	String depositMoney(Deposit request);

	

}

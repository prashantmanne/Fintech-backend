package com.example.fintech.bean;

import lombok.Data;

@Data
public class WithdrawalRequest {
	public long contact;
	public int amount;
	public int pin;
}

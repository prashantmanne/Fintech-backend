package com.example.fintech.bean;

import lombok.Data;

@Data
public class TransferRequest {
  public long senderContact;
  public long receiverContact;
  public int amount;
  public int pin;
  
}

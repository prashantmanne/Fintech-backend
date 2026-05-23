package com.example.fintech.serviceImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.fintech.bean.Deposit;
import com.example.fintech.bean.TransferRequest;
import com.example.fintech.bean.UserBean;
import com.example.fintech.bean.WithdrawalRequest;
import com.example.fintech.entity.User;
import com.example.fintech.repositary.UserRepo;
import com.example.fintech.service.UserService;
import com.google.gson.JsonObject;

import jakarta.transaction.Transactional;

@Service
public class UserServiceImpl implements UserService{
	@Autowired
	UserRepo repo;

	@Override
	public String createUser(UserBean request) {
		boolean userNameExist=repo.existsByUsername(request.getUsername());
		boolean contactExist=repo.existsByContactNo(request.getContactNo());
		if(userNameExist||contactExist) {
			 throw new RuntimeException("Username or Contact already exist");
		}
		if(request.getPin()!=request.getConfirmpin()) {
			throw new RuntimeException("pin and confirm pin doesn't match");
		}
		User user=new User();
		user.setUsername(request.getUsername());
		user.setContactNo(request.getContactNo());
		user.setPin(request.getPin());
		user.setConfirmpin(request.getConfirmpin());
		user.setAmount(request.getAmount());
		repo.save(user);
		JsonObject response=new JsonObject();
		response.addProperty("status", "success");
		response.addProperty("msg", "user created Succesfully");
		
		return response.toString();
	}


	@Override
	@Transactional
	public String transferMoney(TransferRequest request) {
		User sender=repo.findByContactNo(request.getSenderContact()).orElseThrow(()->
			new RuntimeException("user not found")
		);
		User receiver=repo.findByContactNo(request.getReceiverContact()).orElseThrow(()->
		new RuntimeException("user not found")
		);
		if(sender.getAmount()<request.getAmount()) {
			throw new RuntimeException("InsufficientBalance");
			
		}
		if(sender.getPin()!=request.getPin()) {
			throw new RuntimeException("incorrect pin ");
		}
		sender.setAmount(sender.getAmount()-request.getAmount());
		receiver.setAmount(receiver.getAmount()+request.
				getAmount());
		repo.save(sender);
		repo.save(receiver);
		JsonObject response =new JsonObject();
		response.addProperty("status", "success");
		response.addProperty("msg", request.amount+" is succesfully transfered to the "+request.receiverContact);

		
		return response.toString();
	}


	@Override
	@Transactional
	public String withdrawMoney(WithdrawalRequest request) {
		User sender=repo.findByContactNo(request.getContact()).orElseThrow(()->
		new RuntimeException("user not found")
	);
		if(sender.getAmount()<request.getAmount()) {
			throw new RuntimeException("InsufficientBalance");
			
		}
		if(sender.getPin()!=request.getPin()) {
			throw new RuntimeException("incorrect pin ");
		}
		sender.setAmount(sender.getAmount()-request.getAmount());
		repo.save(sender);
		JsonObject response =new JsonObject();
		response.addProperty("status", "success");
		response.addProperty("msg", "withdrawel success");

		return response.toString();
	}


	@Override
	@Transactional
	public String depositMoney(Deposit request) {
		User sender=repo.findByContactNo(request.getContact()).orElseThrow(()->
		new RuntimeException("user not found")
	);
		
		if(sender.getPin()!=request.getPin()) {
			throw new RuntimeException("incorrect pin ");
		}
		sender.setAmount(sender.getAmount()+request.getAmount());
		repo.save(sender);
		JsonObject response =new JsonObject();
		response.addProperty("status", "success");
		response.addProperty("msg", "deposit success");

		return response.toString();
	}

}

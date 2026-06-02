package com.project.onlinepaymentsplitter.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.onlinepaymentsplitter.entity.Payment;
import com.project.onlinepaymentsplitter.repository.PaymentRepository;

@Service
public class PaymentService {
	@Autowired
	PaymentRepository payment;
	
	public List<Payment> fetchPaymentDetails()
	{
		return payment.findAll();
	}
	
	public Payment insertPaymentDetails(Payment data)
	{
		data.setId(0);
		data.setVersion(null);
		return payment.save(data);
	}
	
	public String deletePaymentData(int paymentId)
	{
		if(payment.existsById(paymentId))
		{
			payment.deleteById(paymentId);
			return "Data deleted successfully";
		}
		else
		{
			return "Data not found";
		}
	}
	
	public String updatePaymentData(int paymentId, Payment data)
	{
		if(payment.existsById(paymentId))
		{
			Payment existingPayment = payment.findById(paymentId).get();
			existingPayment.setPayerUserId(data.getPayerUserId());
			existingPayment.setPayeeUserId(data.getPayeeUserId());
			existingPayment.setAmount(data.getAmount());
			existingPayment.setSettledAt(data.getSettledAt());
			payment.save(existingPayment);
			return "Data updated successfully";
		}
		else
		{
			return "Data not found";
		}
	}
}
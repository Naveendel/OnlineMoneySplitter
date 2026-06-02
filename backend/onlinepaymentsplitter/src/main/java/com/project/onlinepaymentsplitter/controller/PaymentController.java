package com.project.onlinepaymentsplitter.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.project.onlinepaymentsplitter.entity.Payment;
import com.project.onlinepaymentsplitter.service.PaymentService;

@RestController
public class PaymentController {
	@Autowired
	public PaymentService paymentService;

	@GetMapping("/fetchPaymentdetails")
	public List<Payment> fetchPaymentDetails()
	{
	   return paymentService.fetchPaymentDetails();
	}
	
	@PostMapping("/insertPaymentdata")
	 public Payment insertPaymentData(@RequestBody Payment data)
	 {
		 return paymentService.insertPaymentDetails(data);
	 }
	 
	@DeleteMapping("/deletePaymentrecordsbyid/{PaymentId}")
	 public String deletePaymentData(@PathVariable int PaymentId)
	 {
		 return paymentService.deletePaymentData(PaymentId);
	 }
	 
	@PutMapping("/updatePaymentdata/{PaymentId}")
	public String updatePaymentData(@PathVariable int PaymentId, @RequestBody Payment data)
	{
		return paymentService.updatePaymentData(PaymentId, data);
	}
}
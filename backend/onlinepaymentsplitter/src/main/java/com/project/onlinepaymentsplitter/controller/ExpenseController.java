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

import com.project.onlinepaymentsplitter.entity.Expense;
import com.project.onlinepaymentsplitter.service.ExpenseService;

@RestController
public class ExpenseController {
	@Autowired
	public ExpenseService expenseService;

	@GetMapping("/fetchExpensedetails")
	public List<Expense> fetchExpenseDetails()
	{
	   return expenseService.fetchExpenseDetails();
	}
	
	@PostMapping("/insertExpensedata")
	 public Expense insertExpenseData(@RequestBody Expense data)
	 {
		 return expenseService.insertExpenseDetails(data);
	 }
	 
	@DeleteMapping("/deleteExpenserecordsbyid/{ExpenseId}")
	 public String deleteExpenseData(@PathVariable int ExpenseId)
	 {
		 return expenseService.deleteExpenseData(ExpenseId);
	 }
	 
	@PutMapping("/updateExpensedata/{ExpenseId}")
	public String updateExpenseData(@PathVariable int ExpenseId, @RequestBody Expense data)
	{
		return expenseService.updateExpenseData(ExpenseId, data);
	}
}
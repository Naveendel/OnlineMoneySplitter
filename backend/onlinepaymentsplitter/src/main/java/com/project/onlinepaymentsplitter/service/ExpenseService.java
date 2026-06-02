package com.project.onlinepaymentsplitter.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.onlinepaymentsplitter.entity.Expense;
import com.project.onlinepaymentsplitter.repository.ExpenseRepository;

@Service
public class ExpenseService {
	@Autowired
	ExpenseRepository expense;
	
	public List<Expense> fetchExpenseDetails()
	{
		return expense.findAll();
	}
	
	public Expense insertExpenseDetails(Expense data)
	{
		data.setId(0);
		data.setVersion(null);
		return expense.save(data);
	}
	
	public String deleteExpenseData(int expenseId)
	{
		if(expense.existsById(expenseId))
		{
			expense.deleteById(expenseId);
			return "Data deleted successfully";
		}
		else
		{
			return "Data not found";
		}
	}
	
	public String updateExpenseData(int expenseId, Expense data)
	{
		if(expense.existsById(expenseId))
		{
			Expense existingExpense = expense.findById(expenseId).get();
			existingExpense.setGroupId(data.getGroupId());
			existingExpense.setName(data.getName());
			existingExpense.setAmount(data.getAmount());
			existingExpense.setPayerUserId(data.getPayerUserId());
			expense.save(existingExpense);
			return "Data updated successfully";
		}
		else
		{
			return "Data not found";
		}
	}
}
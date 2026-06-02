package com.project.onlinepaymentsplitter.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.onlinepaymentsplitter.entity.ExpenseSplit;
import com.project.onlinepaymentsplitter.repository.ExpenseSplitRepository;

@Service
public class ExpenseSplitService {
	@Autowired
	ExpenseSplitRepository expenseSplit;
	
	public List<ExpenseSplit> fetchExpenseSplitDetails()
	{
		return expenseSplit.findAll();
	}
	
	public ExpenseSplit insertExpenseSplitDetails(ExpenseSplit data)
	{
		data.setId(0);
		data.setVersion(null);
		return expenseSplit.save(data);
	}
	
	public String deleteExpenseSplitData(int expenseSplitId)
	{
		if(expenseSplit.existsById(expenseSplitId))
		{
			expenseSplit.deleteById(expenseSplitId);
			return "Data deleted successfully";
		}
		else
		{
			return "Data not found";
		}
	}
	
	public String updateExpenseSplitData(int expenseSplitId, ExpenseSplit data)
	{
		if(expenseSplit.existsById(expenseSplitId))
		{
			ExpenseSplit existingExpenseSplit = expenseSplit.findById(expenseSplitId).get();
			existingExpenseSplit.setExpenseId(data.getExpenseId());
			existingExpenseSplit.setParticipantUserId(data.getParticipantUserId());
			existingExpenseSplit.setAmountOwed(data.getAmountOwed());
			existingExpenseSplit.setIsSettled(data.getIsSettled());
			expenseSplit.save(existingExpenseSplit);
			return "Data updated successfully";
		}
		else
		{
			return "Data not found";
		}
	}
}
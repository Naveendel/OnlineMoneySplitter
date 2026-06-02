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

import com.project.onlinepaymentsplitter.entity.ExpenseSplit;
import com.project.onlinepaymentsplitter.service.ExpenseSplitService;

@RestController
public class ExpenseSplitController {
	@Autowired
	public ExpenseSplitService expenseSplitService;

	@GetMapping("/fetchExpenseSplitdetails")
	public List<ExpenseSplit> fetchExpenseSplitDetails()
	{
	   return expenseSplitService.fetchExpenseSplitDetails();
	}
	
	@PostMapping("/insertExpenseSplitdata")
	 public ExpenseSplit insertExpenseSplitData(@RequestBody ExpenseSplit data)
	 {
		 return expenseSplitService.insertExpenseSplitDetails(data);
	 }
	 
	@DeleteMapping("/deleteExpenseSplitrecordsbyid/{ExpenseSplitId}")
	 public String deleteExpenseSplitData(@PathVariable int ExpenseSplitId)
	 {
		 return expenseSplitService.deleteExpenseSplitData(ExpenseSplitId);
	 }
	 
	@PutMapping("/updateExpenseSplitdata/{ExpenseSplitId}")
	public String updateExpenseSplitData(@PathVariable int ExpenseSplitId, @RequestBody ExpenseSplit data)
	{
		return expenseSplitService.updateExpenseSplitData(ExpenseSplitId, data);
	}
}
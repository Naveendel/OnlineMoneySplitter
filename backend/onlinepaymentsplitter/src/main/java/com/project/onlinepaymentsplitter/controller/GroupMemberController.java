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

import com.project.onlinepaymentsplitter.entity.GroupMember;
import com.project.onlinepaymentsplitter.service.GroupMemberService;

@RestController
public class GroupMemberController {
	@Autowired
	public GroupMemberService groupMemberService;

	@GetMapping("/fetchGroupMemberdetails")
	public List<GroupMember> fetchGroupMemberDetails()
	{
	   return groupMemberService.fetchGroupMemberDetails();
	}
	
	@PostMapping("/insertGroupMemberdata")
	 public GroupMember insertGroupMemberData(@RequestBody GroupMember data)
	 {
		 return groupMemberService.insertGroupMemberDetails(data);
	 }
	 
	@DeleteMapping("/deleteGroupMemberrecordsbyid/{GroupMemberId}")
	 public String deleteGroupMemberData(@PathVariable int GroupMemberId)
	 {
		 return groupMemberService.deleteGroupMemberData(GroupMemberId);
	 }
	 
	@PutMapping("/updateGroupMemberdata/{GroupMemberId}")
	public String updateGroupMemberData(@PathVariable int GroupMemberId, @RequestBody GroupMember data)
	{
		return groupMemberService.updateGroupMemberData(GroupMemberId, data);
	}
}
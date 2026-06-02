package com.project.onlinepaymentsplitter.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.onlinepaymentsplitter.entity.GroupMember;
import com.project.onlinepaymentsplitter.repository.GroupMemberRepository;

@Service
public class GroupMemberService {
	@Autowired
	GroupMemberRepository groupMember;
	
	public List<GroupMember> fetchGroupMemberDetails()
	{
		return groupMember.findAll();
	}
	
	public GroupMember insertGroupMemberDetails(GroupMember data)
	{
		data.setId(0);
		data.setVersion(null);
		return groupMember.save(data);
	}
	
	public String deleteGroupMemberData(int groupMemberId)
	{
		if(groupMember.existsById(groupMemberId))
		{
			groupMember.deleteById(groupMemberId);
			return "Data deleted successfully";
		}
		else
		{
			return "Data not found";
		}
	}
	
	public String updateGroupMemberData(int groupMemberId, GroupMember data)
	{
		if(groupMember.existsById(groupMemberId))
		{
			GroupMember existingGroupMember = groupMember.findById(groupMemberId).get();
			existingGroupMember.setGroupId(data.getGroupId());
			existingGroupMember.setUserId(data.getUserId());
			existingGroupMember.setIsOwner(data.getIsOwner());
			groupMember.save(existingGroupMember);
			return "Data updated successfully";
		}
		else
		{
			return "Data not found";
		}
	}
}
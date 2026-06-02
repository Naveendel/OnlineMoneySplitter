package com.project.onlinepaymentsplitter.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.onlinepaymentsplitter.entity.Group;
import com.project.onlinepaymentsplitter.repository.GroupRepository;

@Service
public class GroupService {
	@Autowired
	GroupRepository group;
	
	public List<Group> fetchGroupDetails()
	{
		return group.findAll();
	}
	
	public Group insertGroupDetails(Group data)
	{
		data.setId(0);
		data.setVersion(null);
		return group.save(data);
	}
	
	public String deleteGroupData(int groupId)
	{
		if(group.existsById(groupId))
		{
			group.deleteById(groupId);
			return "Data deleted successfully";
		}
		else
		{
			return "Data not found";
		}
	}
	
	public String updateGroupData(int groupId, Group data)
	{
		if(group.existsById(groupId))
		{
			Group existingGroup = group.findById(groupId).get();
			existingGroup.setName(data.getName());
			existingGroup.setOwnerId(data.getOwnerId());
			existingGroup.setIsArchived(data.getIsArchived());
			group.save(existingGroup);
			return "Data updated successfully";
		}
		else
		{
			return "Data not found";
		}
	}
}
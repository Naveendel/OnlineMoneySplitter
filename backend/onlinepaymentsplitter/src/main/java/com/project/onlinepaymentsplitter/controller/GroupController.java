package com.project.onlinepaymentsplitter.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.onlinepaymentsplitter.entity.Group;
import com.project.onlinepaymentsplitter.service.GroupService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/groups")
public class GroupController {

    @Autowired
    private GroupService groupService;

    @GetMapping
    public List<Group> getAllGroups() {
        return groupService.fetchGroupDetails();
    }

    @PostMapping
    public Group createGroup(@RequestBody Group data) {
        return groupService.insertGroupDetails(data);
    }

    @PutMapping("/{id}")
    public String updateGroup(@PathVariable int id, @RequestBody Group data) {
        return groupService.updateGroupData(id, data);
    }

    @DeleteMapping("/{id}")
    public String deleteGroup(@PathVariable int id) {
        return groupService.deleteGroupData(id);
    }
}

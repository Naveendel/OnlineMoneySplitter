package com.project.onlinepaymentsplitter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.onlinepaymentsplitter.entity.Group;

@Repository
public interface GroupRepository extends JpaRepository<Group, Integer> {
}
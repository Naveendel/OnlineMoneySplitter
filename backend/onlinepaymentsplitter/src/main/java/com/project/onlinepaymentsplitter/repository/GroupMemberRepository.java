package com.project.onlinepaymentsplitter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.onlinepaymentsplitter.entity.GroupMember;

@Repository
public interface GroupMemberRepository extends JpaRepository<GroupMember, Integer> {
}
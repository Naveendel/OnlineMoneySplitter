import React, { useState, useEffect } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import "./GroupMemberPage.css";

const GroupMemberPage = () => {
  const [groupId, setGroupId] = useState("");
  const [userId, setUserId] = useState("");
  const [members, setMembers] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    const user = localStorage.getItem("user");
    if (!user) {
      navigate("/login");
    }
  }, [navigate]);

  const handleAddMember = async () => {
    try {
      await axios.post(`http://localhost:8080/groups/${groupId}/members`, {
        userId,
      });
      fetchMembers(groupId);
      setUserId("");
    } catch (error) {
      console.error("Error adding member:", error);
    }
  };

  const fetchMembers = async (id) => {
    try {
      const response = await axios.get(`http://localhost:8080/groups/${id}/members`);
      setMembers(response.data);
    } catch (error) {
      console.error("Error fetching members:", error);
    }
  };

  const handleDeleteMember = async (groupId, memberId) => {
    try {
      await axios.delete(`http://localhost:8080/groups/${groupId}/members/${memberId}`);
      fetchMembers(groupId);
    } catch (error) {
      console.error("Error deleting member:", error);
    }
  };

  return (
    <div className="page-container">
      <header>
        <h1>Group Members</h1>
        <button onClick={() => navigate("/group")}>Back to Groups</button>
      </header>

      <section className="form-section">
        <input
          type="number"
          placeholder="Group ID"
          value={groupId}
          onChange={(e) => setGroupId(e.target.value)}
        />
        <input
          type="number"
          placeholder="User ID"
          value={userId}
          onChange={(e) => setUserId(e.target.value)}
        />
        <button onClick={handleAddMember}>Add Member</button>
        <button onClick={() => fetchMembers(groupId)}>View Members</button>
      </section>

      <section className="list-section">
        <h2>Members</h2>
        <ul>
          {members.map((m) => (
            <li key={m.id}>
              <span>User ID: {m.userId}</span>
              <button onClick={() => handleDeleteMember(groupId, m.id)}>Remove</button>
            </li>
          ))}
        </ul>
      </section>
    </div>
  );
};

export default GroupMemberPage;

import React, { useState, useEffect } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import "./GroupPage.css";

const GroupPage = () => {
  const [groups, setGroups] = useState([]);
  const [newGroupName, setNewGroupName] = useState("");
  const [isArchived, setIsArchived] = useState(false);
  const navigate = useNavigate();

  useEffect(() => {
    const user = localStorage.getItem("user");
    if (!user) {
      navigate("/login");
    } else {
      fetchGroups();
    }
  }, [navigate]);

  const fetchGroups = async () => {
    try {
      const response = await axios.get("http://localhost:8080/groups");
      setGroups(response.data);
    } catch (error) {
      console.error("Error fetching groups:", error);
    }
  };

  const handleAddGroup = async () => {
    try {
      const user = JSON.parse(localStorage.getItem("user"));
      const newGroup = {
        name: newGroupName,
        ownerId: user.id,
        isArchived: isArchived,
      };

      console.log("Submitting new group:", newGroup);

      await axios.post("http://localhost:8080/groups", newGroup);
      setNewGroupName("");
      setIsArchived(false);
      fetchGroups();
    } catch (error) {
      console.error("Error adding group:", error);
    }
  };

  const handleDeleteGroup = async (groupId) => {
    try {
      await axios.delete(`http://localhost:8080/groups/${groupId}`);
      fetchGroups();
    } catch (error) {
      console.error("Error deleting group:", error);
    }
  };

  const handleUpdateGroup = async (groupId) => {
    try {
      const user = JSON.parse(localStorage.getItem("user"));
      const updatedGroup = {
        name: newGroupName || groups.find((g) => g.id === groupId).name,
        ownerId: user.id,
        isArchived: isArchived,
      };
      await axios.put(`http://localhost:8080/groups/${groupId}`, updatedGroup);
      fetchGroups();
    } catch (error) {
      console.error("Error updating group:", error);
    }
  };

  const handleLogout = () => {
    localStorage.removeItem("user");
    navigate("/login");
  };

  return (
    <div className="page-container">
      <header>
        <h1>Group Management</h1>
        <div>
          <button onClick={() => navigate("/group-members")}>Manage Members</button>
          <button onClick={handleLogout}>Logout</button>
        </div>
      </header>

      <section className="form-section">
        <input
          type="text"
          placeholder="Enter group name"
          value={newGroupName}
          onChange={(e) => setNewGroupName(e.target.value)}
        />
        <label>
          Archived:
          <input
            type="checkbox"
            checked={isArchived}
            onChange={(e) => setIsArchived(e.target.checked)}
          />
        </label>
        <button onClick={handleAddGroup}>Add Group</button>
      </section>

      <section className="list-section">
        <h2>Your Groups</h2>
        {groups.length === 0 ? (
          <p>No groups available. Add one!</p>
        ) : (
          <ul>
            {groups.map((g) => (
              <li key={g.id}>
                <div>
                  <strong>{g.name}</strong> <br />
                  Owner ID: {g.ownerId} | Archived: {g.isArchived ? "Yes" : "No"}
                </div>
                <div className="actions">
                  <button onClick={() => handleUpdateGroup(g.id)}>Update</button>
                  <button onClick={() => handleDeleteGroup(g.id)}>Delete</button>
                </div>
              </li>
            ))}
          </ul>
        )}
      </section>
    </div>
  );
};

export default GroupPage;

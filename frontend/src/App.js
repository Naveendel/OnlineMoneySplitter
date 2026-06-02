import React from "react";
import { BrowserRouter as Router, Route, Routes, Navigate } from "react-router-dom";
import Loginpage from "./Components/Loginpage";
import GroupPage from "./Components/GroupPage";
import GroupMemberPage from "./Components/GroupMemberPage";
import RegisterPage from "./Components/RegisterPage";

const App = () => {
  return (
    <Router>
      <Routes>
        {/* Default route → redirect to login */}
        <Route path="/" element={<Navigate to="/login" replace />} />

        {/* Authentication */}
        <Route path="/login" element={<Loginpage />} />
        <Route path="/register" element={<RegisterPage />} />

        {/* Group Management */}
        <Route path="/group" element={<GroupPage />} />
        <Route path="/group-members" element={<GroupMemberPage />} />
      </Routes>
    </Router>
  );
};

export default App;

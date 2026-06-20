import React from 'react';
import { NavLink } from 'react-router-dom';

function Sidebar() {
  return (
    <aside className="sidebar">
      <div className="brand">InventoryPro</div>
      <nav>
        <NavLink to="/">Dashboard</NavLink>
        <NavLink to="/products">Products</NavLink>
        <NavLink to="/suppliers">Suppliers</NavLink>
        <NavLink to="/sales">Sales</NavLink>
        <NavLink to="/reports">Reports</NavLink>
        <NavLink to="/activity">Activity</NavLink>
      </nav>
    </aside>
  );
}

export default Sidebar;

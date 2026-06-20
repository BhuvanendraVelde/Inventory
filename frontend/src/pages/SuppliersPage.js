import React, { useEffect, useState } from 'react';
import api from '../services/api';
import Sidebar from '../components/Sidebar';
import Topbar from '../components/Topbar';

function SuppliersPage() {
  const [suppliers, setSuppliers] = useState([]);

  useEffect(() => {
    api.get('/suppliers').then((response) => setSuppliers(response.data));
  }, []);

  return (
    <div className="app-shell">
      <Sidebar />
      <div className="main-panel">
        <Topbar title="Suppliers" />
        <div className="table-card">
          <table>
            <thead>
              <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Phone</th>
                <th>Address</th>
              </tr>
            </thead>
            <tbody>
              {suppliers.map((supplier) => (
                <tr key={supplier.id}>
                  <td>{supplier.supplierId || supplier.id}</td>
                  <td>{supplier.name}</td>
                  <td>{supplier.email}</td>
                  <td>{supplier.phone}</td>
                  <td>{supplier.address}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}

export default SuppliersPage;

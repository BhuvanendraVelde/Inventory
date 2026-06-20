import React, { useEffect, useState } from 'react';
import api from '../services/api';
import Sidebar from '../components/Sidebar';
import Topbar from '../components/Topbar';

function SalesPage() {
  const [sales, setSales] = useState([]);

  useEffect(() => {
    api.get('/sales').then((response) => setSales(response.data));
  }, []);

  return (
    <div className="app-shell">
      <Sidebar />
      <div className="main-panel">
        <Topbar title="Sales" />
        <div className="table-card">
          <table>
            <thead>
              <tr>
                <th>Invoice</th>
                <th>Date</th>
                <th>User</th>
                <th>Total</th>
              </tr>
            </thead>
            <tbody>
              {sales.map((sale) => (
                <tr key={sale.id}>
                  <td>{sale.invoiceNumber}</td>
                  <td>{new Date(sale.saleDate).toLocaleString()}</td>
                  <td>{sale.userId}</td>
                  <td>${sale.totalAmount.toFixed(2)}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}

export default SalesPage;

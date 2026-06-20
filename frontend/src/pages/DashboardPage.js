import React, { useEffect, useState } from 'react';
import api from '../services/api';
import Sidebar from '../components/Sidebar';
import Topbar from '../components/Topbar';
import { LineChart, Line, XAxis, YAxis, Tooltip, ResponsiveContainer, PieChart, Pie, Cell } from 'recharts';

const palette = ['#4e73df', '#1cc88a', '#36b9cc', '#f6c23e', '#e74a3b'];

function DashboardPage() {
  const [metrics, setMetrics] = useState(null);

  useEffect(() => {
    api.get('/dashboard').then((response) => setMetrics(response.data));
  }, []);

  if (!metrics) {
    return <div>Loading dashboard...</div>;
  }

  const salesTrendData = Object.entries(metrics.salesTrend).map(([date, value]) => ({ date, value }));
  const inventoryData = Object.entries(metrics.inventoryDistribution).map(([name, value], index) => ({ name, value, color: palette[index % palette.length] }));

  return (
    <div className="app-shell">
      <Sidebar />
      <div className="main-panel">
        <Topbar title="Dashboard" />
        <div className="dashboard-grid">
          <div className="card small-card">Total Products<div>{metrics.totalProducts}</div></div>
          <div className="card small-card">Total Suppliers<div>{metrics.totalSuppliers}</div></div>
          <div className="card small-card">Total Sales<div>${metrics.totalSales.toFixed(2)}</div></div>
          <div className="card small-card">Low Stock<div>{metrics.lowStockProducts.length}</div></div>
        </div>
        <div className="dashboard-content">
          <div className="card chart-card">
            <h3>Sales Trend</h3>
            <ResponsiveContainer width="100%" height={240}>
              <LineChart data={salesTrendData.reverse()}>
                <XAxis dataKey="date" />
                <YAxis />
                <Tooltip />
                <Line type="monotone" dataKey="value" stroke="#4e73df" strokeWidth={3} />
              </LineChart>
            </ResponsiveContainer>
          </div>
          <div className="card chart-card">
            <h3>Inventory Distribution</h3>
            <ResponsiveContainer width="100%" height={240}>
              <PieChart>
                <Pie data={inventoryData} dataKey="value" nameKey="name" innerRadius={60} outerRadius={90}>
                  {inventoryData.map((entry, index) => (
                    <Cell key={`cell-${index}`} fill={entry.color} />
                  ))}
                </Pie>
                <Tooltip />
              </PieChart>
            </ResponsiveContainer>
          </div>
        </div>
      </div>
    </div>
  );
}

export default DashboardPage;

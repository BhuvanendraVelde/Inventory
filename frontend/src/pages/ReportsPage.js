import React, { useEffect, useState } from 'react';
import api from '../services/api';
import Sidebar from '../components/Sidebar';
import Topbar from '../components/Topbar';

function ReportsPage() {
  const [reports, setReports] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchReports = async () => {
      try {
        // Placeholder for reports endpoint
        setReports({
          inventoryReport: 'Ready for download',
          salesReport: 'Ready for download',
          supplierReport: 'Ready for download'
        });
      } catch (err) {
        console.error('Error loading reports:', err);
      } finally {
        setLoading(false);
      }
    };

    fetchReports();
  }, []);

  const downloadReport = (reportType) => {
    // Placeholder for report download functionality
    console.log(`Downloading ${reportType} report...`);
  };

  return (
    <div className="app-shell">
      <Sidebar />
      <div className="main-panel">
        <Topbar title="Reports" />
        <div className="page-content">
          <h2>Generate Reports</h2>
          {loading ? (
            <div>Loading reports...</div>
          ) : (
            <div className="report-grid">
              <div className="card">
                <h3>Inventory Report</h3>
                <p>Generate comprehensive inventory reports with product details and stock levels.</p>
                <button onClick={() => downloadReport('inventory')}>Download PDF</button>
                <button onClick={() => downloadReport('inventory-excel')}>Download Excel</button>
              </div>
              <div className="card">
                <h3>Sales Report</h3>
                <p>View sales trends, revenue, and transaction details.</p>
                <button onClick={() => downloadReport('sales')}>Download PDF</button>
                <button onClick={() => downloadReport('sales-excel')}>Download Excel</button>
              </div>
              <div className="card">
                <h3>Supplier Report</h3>
                <p>Access supplier information and contact details.</p>
                <button onClick={() => downloadReport('supplier')}>Download PDF</button>
                <button onClick={() => downloadReport('supplier-excel')}>Download Excel</button>
              </div>
            </div>
          )}
        </div>
      </div>
    </div>
  );
}

export default ReportsPage;

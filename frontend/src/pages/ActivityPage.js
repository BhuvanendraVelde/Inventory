import React, { useEffect, useState } from 'react';
import api from '../services/api';
import Sidebar from '../components/Sidebar';
import Topbar from '../components/Topbar';

function ActivityPage() {
  const [activities, setActivities] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchActivities = async () => {
      try {
        const response = await api.get('/activity-logs');
        setActivities(response.data);
      } catch (err) {
        console.error('Error loading activity logs:', err);
        setActivities([]);
      } finally {
        setLoading(false);
      }
    };

    fetchActivities();
  }, []);

  return (
    <div className="app-shell">
      <Sidebar />
      <div className="main-panel">
        <Topbar title="Activity Logs" />
        <div className="page-content">
          <h2>Recent Activities</h2>
          {loading ? (
            <div>Loading activities...</div>
          ) : activities.length === 0 ? (
            <div>No activities recorded yet.</div>
          ) : (
            <table className="activity-table">
              <thead>
                <tr>
                  <th>Timestamp</th>
                  <th>User</th>
                  <th>Action</th>
                  <th>Target Type</th>
                  <th>Details</th>
                </tr>
              </thead>
              <tbody>
                {activities.map((activity, index) => (
                  <tr key={index}>
                    <td>{new Date(activity.timestamp).toLocaleString()}</td>
                    <td>{activity.username}</td>
                    <td>{activity.action}</td>
                    <td>{activity.targetType}</td>
                    <td>{activity.details}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          )}
        </div>
      </div>
    </div>
  );
}

export default ActivityPage;

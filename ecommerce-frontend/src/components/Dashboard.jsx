import React, { useState, useEffect } from 'react';
import { checkHealth } from '../services/api';

const Dashboard = () => {
  const [healthStatus, setHealthStatus] = useState('Checking...');

  useEffect(() => {
    fetchHealth();
  }, []);

  const fetchHealth = async () => {
    try {
      const response = await checkHealth();
      setHealthStatus(response.data);
    } catch (error) {
      setHealthStatus('Server Error');
    }
  };

  return (
    <div style={styles.dashboard}>
      <div style={styles.card}>
        <h2 style={styles.cardTitle}>🏥 System Health</h2>
        <p style={styles.healthStatus}>{healthStatus}</p>
        <button style={styles.button} onClick={fetchHealth}>
          Refresh Status
        </button>
      </div>
    </div>
  );
};

const styles = {
  dashboard: {
    padding: '20px',
  },
  card: {
    background: 'white',
    borderRadius: '15px',
    padding: '30px',
    boxShadow: '0 4px 15px rgba(0,0,0,0.1)',
    textAlign: 'center',
    maxWidth: '400px',
    margin: '0 auto',
  },
  cardTitle: {
    color: '#667eea',
    marginBottom: '15px',
  },
  healthStatus: {
    fontSize: '1.5em',
    color: '#28a745',
    fontWeight: 'bold',
    margin: '20px 0',
  },
  button: {
    padding: '12px 30px',
    background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
    color: 'white',
    border: 'none',
    borderRadius: '25px',
    cursor: 'pointer',
    fontSize: '16px',
    fontWeight: '600',
    boxShadow: '0 4px 15px rgba(102, 126, 234, 0.4)',
    transition: 'all 0.3s ease',
  },
};

export default Dashboard;

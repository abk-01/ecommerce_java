import React, { useState } from 'react';
import Header from './components/Header';
import Dashboard from './components/Dashboard';
import ProductList from './components/ProductList';
import AddProduct from './components/AddProduct';
import UserRegistration from './components/UserRegistration';

function App() {
  const [activeTab, setActiveTab] = useState('dashboard');
  const [refreshProducts, setRefreshProducts] = useState(0);

  const handleProductAdded = () => {
    setRefreshProducts(prev => prev + 1);
    setActiveTab('products');
  };

  return (
    <div style={styles.app}>
      <Header />
      
      <nav style={styles.nav}>
        <button 
          style={activeTab === 'dashboard' ? {...styles.navButton, ...styles.activeButton} : styles.navButton}
          onClick={() => setActiveTab('dashboard')}
        >
          🏠 Dashboard
        </button>
        <button 
          style={activeTab === 'products' ? {...styles.navButton, ...styles.activeButton} : styles.navButton}
          onClick={() => setActiveTab('products')}
        >
          📦 Products
        </button>
        <button 
          style={activeTab === 'addProduct' ? {...styles.navButton, ...styles.activeButton} : styles.navButton}
          onClick={() => setActiveTab('addProduct')}
        >
          ➕ Add Product
        </button>
        <button 
          style={activeTab === 'register' ? {...styles.navButton, ...styles.activeButton} : styles.navButton}
          onClick={() => setActiveTab('register')}
        >
          👤 Register User
        </button>
      </nav>

      <main style={styles.main}>
        {activeTab === 'dashboard' && <Dashboard />}
        {activeTab === 'products' && <ProductList key={refreshProducts} />}
        {activeTab === 'addProduct' && <AddProduct onProductAdded={handleProductAdded} />}
        {activeTab === 'register' && <UserRegistration />}
      </main>

      <footer style={styles.footer}>
        <p>© 2026 AI E-Commerce System | Built with React & Spring Boot</p>
      </footer>
    </div>
  );
}

const styles = {
  app: {
    minHeight: '100vh',
    background: '#f5f5f5',
    display: 'flex',
    flexDirection: 'column',
  },
  nav: {
    background: 'white',
    padding: '15px 20px',
    display: 'flex',
    gap: '10px',
    justifyContent: 'center',
    boxShadow: '0 2px 4px rgba(0,0,0,0.1)',
    flexWrap: 'wrap',
  },
  navButton: {
    padding: '12px 25px',
    background: '#f0f0f0',
    color: '#333',
    border: 'none',
    borderRadius: '20px',
    cursor: 'pointer',
    fontSize: '15px',
    fontWeight: '600',
    transition: 'all 0.3s ease',
  },
  activeButton: {
    background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
    color: 'white',
    boxShadow: '0 4px 15px rgba(102, 126, 234, 0.4)',
  },
  main: {
    flex: 1,
    padding: '20px',
  },
  footer: {
    background: '#333',
    color: 'white',
    textAlign: 'center',
    padding: '20px',
    marginTop: '40px',
  },
};

export default App;

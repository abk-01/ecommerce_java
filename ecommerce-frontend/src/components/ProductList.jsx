import React, { useState, useEffect } from 'react';
import { getAllProducts, deleteProduct } from '../services/api';

const ProductList = () => {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    fetchProducts();
  }, []);

  const fetchProducts = async () => {
    try {
      setLoading(true);
      const response = await getAllProducts();
      setProducts(response.data);
      setError(null);
    } catch (err) {
      setError('Failed to load products');
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this product?')) {
      try {
        await deleteProduct(id);
        fetchProducts();
      } catch (err) {
        alert('Failed to delete product');
      }
    }
  };

  if (loading) return <div style={styles.loading}>Loading products...</div>;
  if (error) return <div style={styles.error}>{error}</div>;

  return (
    <div style={styles.container}>
      <div style={styles.header}>
        <h2>📦 Products</h2>
        <button style={styles.refreshButton} onClick={fetchProducts}>
          🔄 Refresh
        </button>
      </div>
      
      {products.length === 0 ? (
        <p style={styles.noProducts}>No products available. Add some products to get started!</p>
      ) : (
        <div style={styles.grid}>
          {products.map((product) => (
            <div key={product.productId} style={styles.card}>
              <h3 style={styles.productName}>{product.productName}</h3>
              <p style={styles.description}>{product.description}</p>
              <div style={styles.details}>
                <span style={styles.price}>${product.price}</span>
                <span style={styles.category}>{product.category}</span>
              </div>
              <div style={styles.meta}>
                <span>Stock: {product.quantity}</span>
                <span>Brand: {product.brand || 'N/A'}</span>
              </div>
              <div style={styles.stats}>
                <span>👁️ {product.viewCount || 0}</span>
                <span>🛒 {product.purchaseCount || 0}</span>
                <span>⭐ {product.rating || 'N/A'}</span>
              </div>
              <button 
                style={styles.deleteButton}
                onClick={() => handleDelete(product.productId)}
              >
                Delete
              </button>
            </div>
          ))}
        </div>
      )}
    </div>
  );
};

const styles = {
  container: {
    padding: '20px',
    maxWidth: '1200px',
    margin: '0 auto',
  },
  header: {
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: '20px',
  },
  refreshButton: {
    padding: '10px 20px',
    background: '#667eea',
    color: 'white',
    border: 'none',
    borderRadius: '20px',
    cursor: 'pointer',
    fontWeight: '600',
  },
  loading: {
    textAlign: 'center',
    padding: '50px',
    fontSize: '1.2em',
    color: '#667eea',
  },
  error: {
    textAlign: 'center',
    padding: '50px',
    fontSize: '1.2em',
    color: '#dc3545',
  },
  noProducts: {
    textAlign: 'center',
    padding: '50px',
    fontSize: '1.1em',
    color: '#666',
  },
  grid: {
    display: 'grid',
    gridTemplateColumns: 'repeat(auto-fill, minmax(300px, 1fr))',
    gap: '20px',
  },
  card: {
    background: 'white',
    borderRadius: '15px',
    padding: '25px',
    boxShadow: '0 4px 15px rgba(0,0,0,0.1)',
    transition: 'transform 0.3s ease, box-shadow 0.3s ease',
  },
  productName: {
    color: '#333',
    marginBottom: '10px',
    fontSize: '1.3em',
  },
  description: {
    color: '#666',
    marginBottom: '15px',
    fontSize: '0.9em',
    lineHeight: '1.5',
  },
  details: {
    display: 'flex',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: '10px',
  },
  price: {
    fontSize: '1.5em',
    fontWeight: 'bold',
    color: '#667eea',
  },
  category: {
    background: '#e3f2fd',
    padding: '5px 15px',
    borderRadius: '15px',
    fontSize: '0.85em',
    color: '#1976d2',
  },
  meta: {
    display: 'flex',
    justifyContent: 'space-between',
    fontSize: '0.85em',
    color: '#666',
    marginBottom: '10px',
  },
  stats: {
    display: 'flex',
    justifyContent: 'space-around',
    padding: '10px 0',
    borderTop: '1px solid #eee',
    marginTop: '10px',
    fontSize: '0.9em',
  },
  deleteButton: {
    marginTop: '10px',
    padding: '8px 20px',
    background: '#dc3545',
    color: 'white',
    border: 'none',
    borderRadius: '20px',
    cursor: 'pointer',
    fontSize: '0.9em',
    width: '100%',
  },
};

export default ProductList;

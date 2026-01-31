import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Add token to every request
api.interceptors.request.use((config) => {
  const token = localStorage.getItem('token');
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

export const authAPI = {
  register: (name, email, password, role) =>
    api.post('/auth/register', { email, password, role }),
  
  login: (email, password, role) =>
    api.post('/auth/login', { email, password, role }),
  
  getCurrentUser: () => api.get('/auth/me'),
};

export const propertyAPI = {
  getAllProperties: (page = 0, size = 10) =>
    api.get(`/properties?page=${page}&size=${size}`),
  
  getPropertyById: (id) => api.get(`/properties/${id}`),
  
  createProperty: (data) => api.post('/properties', data),
  
  updateProperty: (id, data) => api.put(`/properties/${id}`, data),
  
  deleteProperty: (id) => api.delete(`/properties/${id}`),
  
  getUserProperties: () => api.get('/properties/user/my-properties'),
  
  searchProperties: (filters) => api.get('/properties/search', { params: filters }),
};

export const adminAPI = {
  getAllUsers: () => api.get('/admin/users'),
  
  getUserById: (id) => api.get(`/admin/users/${id}`),
  
  updateUser: (id, data) => api.put(`/admin/users/${id}`, data),
  
  deleteUser: (id) => api.delete(`/admin/users/${id}`),
  
  deactivateUser: (id) => api.put(`/admin/users/${id}/deactivate`),
  
  getPendingProperties: (page = 0, size = 10) =>
    api.get(`/admin/properties/pending?page=${page}&size=${size}`),
  
  approveProperty: (id) => api.put(`/admin/properties/${id}/approve`),
  
  rejectProperty: (id) => api.put(`/admin/properties/${id}/reject`),
};

export default api;

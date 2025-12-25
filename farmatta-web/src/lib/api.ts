import axios from 'axios'

const API_BASE_URL = 'http://localhost:8080'

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
})

api.interceptors.request.use((config) => {
  const token = localStorage.getItem('token')
  if (token) {
    config.headers.Authorization = `Bearer ${token}`
  }
  return config
})

export const authAPI = {
  login: (credentials: { email: string; password: string }) =>
    api.post('/auth/login', credentials),
  register: (userData: { name: string; email: string; password: string; role: string }) =>
    api.post('/auth/register', userData),
}

export const cropAPI = {
  getAll: () => api.get('/crops'),
  getMyCrops: () => api.get('/crops/my-crops'),
  getById: (id: number) => api.get(`/crops/${id}`),
  create: (cropData: any) => api.post('/crops', cropData),
  update: (id: number, cropData: any) => api.put(`/crops/${id}`, cropData),
  delete: (id: number) => api.delete(`/crops/${id}`),
}

export const landAPI = {
  getAll: () => api.get('/land'),
  getMyLand: () => api.get('/land/my-land'),
  getById: (id: number) => api.get(`/land/${id}`),
  create: (landData: any) => api.post('/land', landData),
  update: (id: number, landData: any) => api.put(`/land/${id}`, landData),
  delete: (id: number) => api.delete(`/land/${id}`),
}

export const marketplaceAPI = {
  getAll: () => api.get('/marketplace'),
  getAvailable: () => api.get('/marketplace/available'),
  getMyListings: () => api.get('/marketplace/my-listings'),
  getById: (id: number) => api.get(`/marketplace/${id}`),
  create: (listingData: any) => api.post('/marketplace', listingData),
  update: (id: number, listingData: any) => api.put(`/marketplace/${id}`, listingData),
  markAsSold: (id: number) => api.put(`/marketplace/${id}/mark-sold`),
  delete: (id: number) => api.delete(`/marketplace/${id}`),
}

export const transactionAPI = {
  getAll: () => api.get('/transactions'),
  getMyTransactions: () => api.get('/transactions/my-transactions'),
  getBuyerTransactions: () => api.get('/transactions/buyer'),
  getFarmerTransactions: () => api.get('/transactions/farmer'),
  getById: (id: number) => api.get(`/transactions/${id}`),
  initiate: (listingId: number) => api.post(`/transactions/initiate/${listingId}`),
  complete: (id: number) => api.put(`/transactions/${id}/complete`),
}

export default api

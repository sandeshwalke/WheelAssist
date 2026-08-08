const API_BASE_URL = '/api';

// Helper to get stored auth data
export const getStoredAuth = () => {
  try {
    const authData = localStorage.getItem('wheel_assist_auth');
    return authData ? JSON.parse(authData) : null;
  } catch (err) {
    return null;
  }
};

export const setStoredAuth = (authData) => {
  if (authData) {
    localStorage.setItem('wheel_assist_auth', JSON.stringify(authData));
  } else {
    localStorage.removeItem('wheel_assist_auth');
  }
};

// Generic fetch wrapper with auth header & error handling
async function request(endpoint, options = {}) {
  const auth = getStoredAuth();
  const headers = {
    'Content-Type': 'application/json',
    ...(options.headers || {}),
  };

  if (auth && auth.token) {
    headers['Authorization'] = `Bearer ${auth.token}`;
  }

  const config = {
    ...options,
    headers,
  };

  try {
    const response = await fetch(`${API_BASE_URL}${endpoint}`, config);
    
    if (response.status === 204) {
      return null;
    }

    const data = await response.json().catch(() => null);

    if (!response.ok) {
      const errorMessage = data?.message || data?.error || `Request failed with status ${response.status}`;
      throw new Error(errorMessage);
    }

    return data;
  } catch (error) {
    console.error(`API Error on [${options.method || 'GET'}] ${endpoint}:`, error.message);
    throw error;
  }
}

// Authentication APIs
export const authApi = {
  login: (credentials) => request('/auth/login', {
    method: 'POST',
    body: JSON.stringify(credentials),
  }),

  register: (userData) => request('/users/register', {
    method: 'POST',
    body: JSON.stringify(userData),
  }),

  forgotPassword: (email) => request('/auth/forgot-password', {
    method: 'POST',
    body: JSON.stringify({ email }),
  }),

  resetPassword: (token, newPassword) => request('/auth/reset-password', {
    method: 'POST',
    body: JSON.stringify({ token, newPassword }),
  }),
};

// Vehicles APIs
export const vehicleApi = {
  getByUser: (userId) => request(`/vehicles/user/${userId}`),
  
  add: (vehicleData) => request('/vehicles/add', {
    method: 'POST',
    body: JSON.stringify(vehicleData),
  }),

  update: (vehicleId, vehicleData) => request(`/vehicles/${vehicleId}`, {
    method: 'PUT',
    body: JSON.stringify(vehicleData),
  }),

  delete: (vehicleId) => request(`/vehicles/delete/${vehicleId}`, {
    method: 'DELETE',
  }),
};

// User APIs
export const userApi = {
  getAll: () => request('/users/getall'),
  getById: (userId) => request(`/users/${userId}`),
  update: (userId, userData) => request(`/users/${userId}`, {
    method: 'PUT',
    body: JSON.stringify(userData),
  }),
  delete: (userId) => request(`/users/${userId}`, {
    method: 'DELETE',
  }),
};

// Work Orders APIs
export const workorderApi = {
  create: (workorderData) => request('/workorders/add', {
    method: 'POST',
    body: JSON.stringify(workorderData),
  }),

  getAll: () => request('/workorders/getall'),

  getByUser: (userId) => request(`/workorders/user/${userId}`),

  getUnassigned: () => request('/workorders/unassigned'),

  getByMechanic: (mechanicId) => request(`/workorders/mechanic/${mechanicId}`),

  assignToSelf: (workorderId) => request(`/workorders/${workorderId}/assign`, {
    method: 'PUT',
  }),

  updateStatus: (workorderId, status) => request(`/workorders/${workorderId}/status`, {
    method: 'PUT',
    body: JSON.stringify({ status }),
  }),

delete: (workorderId) => request(`/workorders/delete/${workorderId}`, {
    method: 'DELETE',
}),
};

// Job Cards APIs
export const jobCardApi = {
  create: (workorderId) => request('/jobcards/add', {
    method: 'POST',
    body: JSON.stringify({ workorderId }),
  }),

  getByWorkorder: (workorderId) => request(`/jobcards/workorder/${workorderId}`),

  update: (jobId, updateData) => request(`/jobcards/${jobId}`, {
    method: 'PUT',
    body: JSON.stringify(updateData),
  }),
};

// Parts APIs
export const partApi = {
  add: (jobId, partData) => request(`/parts/jobcard/${jobId}/add`, {
    method: 'POST',
    body: JSON.stringify(partData),
  }),

  getByJobCard: (jobId) => request(`/parts/jobcard/${jobId}`),

  delete: (partId) => request(`/parts/${partId}`, {
    method: 'DELETE',
  }),
};

// Invoice APIs
export const invoiceApi = {
  generate: (jobId, labourCost) => request('/invoices/generate', {
    method: 'POST',
    body: JSON.stringify({ jobId, labourCost }),
  }),

  getById: (invoiceId) => request(`/invoices/${invoiceId}`),

  getByJobCard: (jobId) => request(`/invoices/jobcard/${jobId}`),

  getAll: () => request('/invoices/getall'),
};

// Payment APIs
export const paymentApi = {
  createOrder: (invoiceId) => request(`/payments/create-order/${invoiceId}`, {
    method: 'POST',
  }),

  verify: (paymentVerifyData) => request('/payments/verify', {
    method: 'POST',
    body: JSON.stringify(paymentVerifyData),
  }),
};


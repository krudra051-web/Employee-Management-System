
import axios from 'axios';

// Backend base URL
const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080/api';

console.log(API_BASE_URL)
// Create one Axios instance for all APIs
const api = axios.create({
    baseURL: API_BASE_URL
});

// Configure Basic Authentication
export const setBasicAuth = (username, password) => {
    api.defaults.auth = {
        username: username,
        password: password
    };
};

// Clear authentication during logout
export const clearBasicAuth = () => {
    delete api.defaults.auth;
};

// Register user
export const registerUser = (register) => {
    return api.post('/auth/register', register);
};

// Get current authenticated user
export const getCurrentUser = () => {
    return api.get('/auth/me');
};

// Get all employees
export const getAllEmployees = () => {
    return api.get('/employee/all');
};

// Add employee
export const addEmployee = (employee) => {
    return api.post('/employee', employee);
};

// Update employee
export const updateEmployee = (id, employee) => {
    return api.put(`/employee/${id}`, employee);
};

// Delete employee
export const deleteEmployee = (id) => {
    return api.delete(`/employee/${id}`);
};

// Pagination and sorting
export const getEmployeesWithPagination = (
    page, size, sortBy = 'firstName', direction = 'asc'
) => {
    return api.get('/employee/pagination', {
        params: { page, size, sortBy, direction }
    });
};

// Employee statistics
export const getEmployeeStatistics = () => {
    return api.get('/employee/statistics');
};

// Search employees
export const searchEmployees = (
    keyword, page, size, sortBy = 'firstName', direction = 'asc'
) => {
    return api.get('/employee/search', {
        params: { keyword, page, size, sortBy, direction }
    });
};

export default api;

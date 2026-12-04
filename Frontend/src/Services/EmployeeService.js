import axios from 'axios';  // to send HTTP request to API 
// Axios helps to connect backend APIs with React application. and use their respones to dispaly contnets on UI.



const api = axios.create({   // create() to create axios
    baseURL: 'http://localhost:8080/api/employee',
});

// Connect to Register Api in backed to register user
export const registerUser = (register) => {
    return api.post('http://localhost:8080/api/auth/register', register);  // register object is added as JSON object(Request body)
};



export const getAllEmployees = () => {  // get all employee recoreds (with each request username and password is sent to backend for verification to provide access to protected APIs )
    return api.get('/all');
};

export const addEmployee = (employee) => {// add employee data to backend
    return api.post('', employee);   // need same end point and employee JSON object as request body
};

export const updateEmployee = (id, employee) => { // updates an employee using id
    return api.put(`/${id}`, employee);
};

export const deleteEmployee = (id) => { // deletes employee using id
    return api.delete(`/${id}`); // path variable 
};

// finds employee with pagination and sorting from backend API
export const getEmployeesWithPagination = (page, size, sortBy = 'firstName', direction = 'asc') => {
    return api.get('/pagination', {                          // Request parameters are send as JSON object.
        params: {
            page: page,
            size: size,
            sortBy: sortBy,
            direction: direction
        }
    });
};

// After user logins in application then provides username and password
// HTTP Basic Authentication-- configure  username and password(basic authentication details) using axios default auth property for API request. 
// and user crendentials are removed  when user log out from application.
// axios istance contains basic authentication configuration

// configure or set user credentials using axios defaults  auth property with "api"
export const setBasicAuth = (username, password) => { // every request made with "api" carry loggedin (authenticated) user credentials in backend
    api.defaults.auth = {
        username: username,
        password: password          // configure username and password for api request using auth property of axios.
    };
};

// To remove user credentials during logout using axios deafaults and auth property.
export const clearBasicAuth = () => {
    delete api.defaults.auth;           // use delete before axios auth property
};


// role based access control  -- to get username and role of current autenticated user who is already logged in application.
// To verify or authenticate user by sending request to protected API in backend after successful verfication it gives current user details as response.
export const getCurrentUser = () => {   // Fetch current user from backend
    return api.get('http://localhost:8080/api/auth/me');
};

// To connect with Employee Statistics API in backend
export const getEmployeeStatistics = () => {
    return api.get('/statistics');
};
// To search employees based on all fields in search box
export const searchEmployees = (
    keyword, page, size, sortBy = 'firstName', direction = 'asc') => {
    return api.get('/search', {
        params: { keyword, page, size, sortBy, direction }
    });
};
export default api;

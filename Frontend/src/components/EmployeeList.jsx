import { useState, useEffect } from 'react';
import { getAllEmployees, addEmployee, updateEmployee, deleteEmployee, getEmployeesWithPagination, searchEmployees } from '../Services/EmployeeService';

function EmployeeList({ employees, setEmployees, isAdmin, refreshStatistics, refreshDepartmentData, selectedDepartment, allEmployees, onClearDepartment }) {  // use same keys while destructuring props

    const [firstName, setFirstName] = useState(''); // intially firstName is empty
    const [lastName, setLastName] = useState('');
    const [department, setDepartment] = useState('');
    const [email, setEmail] = useState('');
    const [salary, setSalary] = useState('');
    const [editId, setEditId] = useState(null);
    const [search, setSearch] = useState('');
    const [loading, setLoading] = useState(false); // loading state
    const [error, setError] = useState('');// for friendly message 
    const [toast, setToast] = useState({
        message: '',
        type: ''
    });

    // Pagination states
    const [currentPage, setCurrentPage] = useState(0);
    const [pageSize, setPageSize] = useState(5);  // initial state of page size(no of emp per page = 5)
    const [totalPages, setTotalPages] = useState(0);
    const [sortBy, setSortBy] = useState('firstName'); // intial state of sorting-- firstName
    const [direction, setDirection] = useState('asc');  // intitial state of order-- ascending

    const [selectedEmployee, setSelectedEmployee] = useState(null); // view employee

    // When component loads useEffect() executes to display employees on current page.
    useEffect(() => {
        fetchPaginatedEmployees(currentPage, pageSize);  // calls fetchPaginatedEmployee() (function get automatically called when user login into application)

    }, []);


    // Add Employee

    const handleAddEmployee = async (e) => { // to verify all inputs fiels has value
        e.preventDefault();
        // Inputs must be filled validation
        if (!firstName.trim() || !lastName.trim() || !department.trim() || !salary || !email.trim()) {
            alert("Please fill all fields");
            return;
        }

        // Email and salary validations

        const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

        if (!emailPattern.test(email)) {         // Regx for email pattern matching
            alert("Please enter a valid email address!");
            return;
        }

        // Salary validation
        if (isNaN(Number(salary)) || Number(salary) < 0) {
            alert("Please enter a valid non-negative salary!");
            return;
        }

        // create newEmployee employee object based on input data
        const newEmployee = {
            firstName: String(firstName),
            lastName: String(lastName),
            email: String(email),
            department: String(department),
            salary: Number(salary)
        };

        try {
            await addEmployee(newEmployee);  // send post request to API to add new employee in DB
            showToast("Employee added successfully!", "success");
            if (search.trim()) {// if user is searching at the same time 
                handleSearch(search, currentPage); // (current opened searched page will not change  )if user is searching then show searched (filtered) paginated data.
            } else {
                fetchPaginatedEmployees(currentPage, pageSize);      // (return  same current page after adding employee  )fetch paginated data after adding employee to show modified data on UI
            }
            await refreshStatistics();  // To refersh Dashboard Statistics after adding employee
            await refreshDepartmentData();// To refresh Department data after adding employee
            setEmail('');
            setFirstName('');
            setDepartment('');// set states of all fields back to intial state.
            setSalary('');
            setLastName('');
        }
        catch (error) {
            console.error("Error adding employees" + error);
            showToast(error.response?.data?.message || "Failed to add employee. Please try again.", "error");
        }
    }

    // Cancel Edit function 
    const handleCancelEdit = () => {
        setEditId(null);
        setFirstName('');
        setLastName('');
        setDepartment('');
        setEmail('');
        setSalary('');
    };

    // Edit Enambed 
    const handleEditEmployee = (employee) => {
        setEditId(employee.id);

        setFirstName(employee.firstName);
        setLastName(employee.lastName);
        setDepartment(employee.department);
        setSalary(employee.salary);
        setEmail(employee.email);

        setSelectedEmployee(null);
    };


    // Update Employee-- when user makes changes in any field using input element then state of that variable changes . .. and then clicks update which calls this method.

    const handleUpdateEmployee = async (e) => {
        e.preventDefault();
        const updatedEmployee = {   // updated employee object after changes
            firstName: firstName,
            lastName: lastName,
            email: String(email),
            department: department,
            salary: String(salary)
        }
        try {
            await updateEmployee(editId, updatedEmployee);   // Post request to API
            showToast("Employee updated successfully!", "success");
            if (search.trim()) {
                handleSearch(search, currentPage);                    // continue to show  current page already present (will not change)
            } else {
                fetchPaginatedEmployees(currentPage, pageSize);            // show current page already present in the UI. after updating.
            }
            await refreshStatistics();  // calling fn will update the state (statistics)  in  App.jsx 
            await refreshDepartmentData(); // calling fn will update the state (allEmployees) in App.jsx to refersh Department data
            setEditId(null);
            setFirstName('');
            setLastName('');
            setDepartment('');// all fields back to intital state
            setSalary('');
            setEmail('');
        }
        catch (error) {
            console.error("Error updating employees" + error);
            showToast(error.response?.data?.message || "Failed to update employee. Please try again.", "error");
        }
    }

    // Delete employee
    const handleDeleteEmployee = async (id) => {
        const confirmDelete = window.confirm(
            "Are you sure you want to delete this employee?"
        );

        if (!confirmDelete) return;

        try {
            await deleteEmployee(id); // delete request to API

            showToast("Employee deleted successfully!", "success");

            if (search.trim()) {
                if (employees.length === 1 && currentPage > 0) { // if we are last page
                    handleSearch(search, currentPage - 1);      // go to one page back.      
                } else {
                    handleSearch(search, currentPage);  // maintain current pgae
                }
            } else {
                if (employees.length === 1 && currentPage > 0) { // if we are on last page and we  one delete employee then we get empty page (dont fetch last page)
                    fetchPaginatedEmployees(currentPage - 1, pageSize);// go one page back.
                } else {
                    fetchPaginatedEmployees(currentPage, pageSize); // maintain current page.
                }
            }
            await refreshStatistics(); // update dashboard
            await refreshDepartmentData();
        } catch (error) {
            console.error("Error deleting employee:", error);
            showToast(error.response?.data?.message || "Failed to delete employee. Please try again.", "error");
        }
    };






    // Pagination function executes when component loads 

    const fetchPaginatedEmployees = async (page, size, selectedSort = sortBy, selectedDirection = direction) => {
        setLoading(true);  //  loading indicator starts  before fetching employees
        setError('');     // Clear previous error message
        try {
            const response = await getEmployeesWithPagination(page, size, selectedSort, selectedDirection);  // states are passed as method arguments 
            const pageData = response.data.data;      // returns page. 
            setEmployees(pageData.content); // to get employees on current page and set into employees to display on UI
            setTotalPages(pageData.totalPages);
            setCurrentPage(pageData.number); // set current page to current page number
        } catch (error) {
            console.error("Error fetching employees:", error); // JS Error
            setError(error.response?.data?.message || "Unable to load employees , Please try again..") // ERROR MESSAGE
        } finally {
            setLoading(false);   // after fetching emp or error ---> stops the loading indicator
        }
    };

    // Notification function
    const showToast = (message, type) => {
        setToast({ message, type });

        setTimeout(() => {            // to execute a function after a delay.
            setToast({ message: '', type: '' });// toast disappear after 3 sec
        }, 3000);
    };

    // searching based on keyword with pagination and sorting
    const handleSearch = async (keyword, page = 0) => {  // searching of data always starts from page no 0
        setLoading(true);
        setError('');

        try {
            const response = await searchEmployees(keyword, page, pageSize, sortBy, direction);// pageSize , sortBy , direction through state i.e dynamic 

            const pageData = response.data.data; // actual response is page

            setEmployees(pageData.content); // to set employees same as present on fetched page number.
            setTotalPages(pageData.totalPages);
            setCurrentPage(pageData.number);  // to set current page  to current page number

        } catch (error) {
            console.error("Error searching employees:", error);
            setError(error.response?.data?.message || "Unable to search employees. Please try again.");
        } finally {
            setLoading(false);
        }
    };

    // Display filtered employees based on selected departments
    let displayedEmployees = selectedDepartment ? allEmployees.filter(employee =>
        employee.department.toLowerCase() === selectedDepartment.toLowerCase()) : employees; // comparing selected department with emp department

    // searching based on selected depatment 
    if (selectedDepartment && search.trim()) {
        const keyword = search.toLowerCase();

        displayedEmployees = displayedEmployees.filter(employee =>
            employee.firstName.toLowerCase().includes(keyword) ||
            employee.lastName.toLowerCase().includes(keyword) ||
            employee.email.toLowerCase().includes(keyword) ||
            employee.department.toLowerCase().includes(keyword)
        );
    }
    // Sorting based on selected department on salary and name.
    if (selectedDepartment) {
        displayedEmployees = [...displayedEmployees].sort((a, b) => {
            let result;

            if (sortBy === 'salary' || sortBy === 'id') {
                result = Number(a[sortBy]) - Number(b[sortBy]);
            } else {
                result = String(a[sortBy] ?? '')
                    .localeCompare(String(b[sortBy] ?? ''));
            }

            return direction === 'asc' ? result : -result;
        });
    }


    return (
        <section className="employee-section">

            {/* To display Message after Adding , updating and Deleting employees  */}
            {toast.message && (
                <div className={`toast ${toast.type}`}>
                    {toast.message}
                </div>
            )}

            {/* Add Employee Section -- Only Admin access (hide the functionality using conditional structuring )*/}
            {isAdmin && (<h2> {editId ? 'Update Employee' : 'Add Employee'}  </h2>)}

            {isAdmin && (
                <form
                    className="employee-form"
                    onSubmit={editId ? handleUpdateEmployee : handleAddEmployee}
                >

                    <input
                        placeholder="Employee First Name"
                        value={firstName}
                        onChange={(e) => setFirstName(e.target.value)}
                    />

                    <input
                        placeholder="Employee Last Name"
                        value={lastName}
                        onChange={(e) => setLastName(e.target.value)}
                    />

                    <input
                        placeholder="Department"
                        value={department}
                        onChange={(e) => setDepartment(e.target.value)}
                    />

                    <input
                        type="number"
                        placeholder="Salary"
                        value={salary}
                        onChange={(e) => setSalary(e.target.value)}
                    />

                    <input
                        type="email"
                        placeholder="Email"
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}
                    />

                    <button type="submit">
                        {editId ? 'Update Employee' : 'Add Employee'}
                    </button>

                    {editId && (   // To cancel edit option and go back to add option
                        <button
                            type="button"
                            onClick={handleCancelEdit}
                            className="cancel-edit-btn"
                        >
                            Cancel
                        </button>
                    )}
                </form>
            )}

            { /*  Displayed when user selects any department in department optioin */}
            {selectedDepartment && (
                <div className="selected-department">
                    <span>
                        Showing employees from: <strong>{selectedDepartment}</strong>
                    </span>
                    <button onClick={onClearDepartment}>
                        Show All Employees
                    </button>
                </div>
            )}

            {/* Employee List Section */}
            <h2>Employee List</h2>
            {error && <p className="error-message">{error}</p>}  {/* show error message when fetching of employees causes error.*/}
            {loading && <p>Loading employees...</p>}              {/* while api is fetching data show loading emp...  */}

            <input
                type="text"
                className="search-input"
                placeholder="Search employees..."
                value={search}

                onChange={(e) => {
                    const keyword = e.target.value;
                    setSearch(keyword);

                    if (!selectedDepartment) {
                        handleSearch(keyword, 0);
                    }
                }}
            />


            {/* Page Size */}
            <div className="page-size">
                <label>Employees per page: </label>

                <select
                    value={pageSize}
                    onChange={(e) => {
                        const size = Number(e.target.value);
                        setPageSize(size);
                        fetchPaginatedEmployees(0, size); // paginated output
                    }}
                >
                    <option value={5}>5</option>
                    <option value={10}>10</option>
                    <option value={20}>20</option>
                </select>
            </div>


            {/* selecting sorting order */}
            <div className="sort-controls">
                <select
                    value={direction}
                    onChange={(e) => {
                        const selectedDirection = e.target.value;
                        setDirection(selectedDirection);

                        if (!selectedDepartment) {
                            if (search.trim()) {
                                handleSearch(search, 0);
                            } else {
                                fetchPaginatedEmployees(0, pageSize, selectedSort, direction);
                            }
                        }
                    }}>
                    <option value="asc">Ascending</option>
                    <option value="desc">Descending</option>
                </select>


                {/* Sorting by fields*/}
                <select
                    value={sortBy}
                    onChange={(e) => {
                        const selectedSort = e.target.value;
                        setSortBy(selectedSort);
                        if (!selectedDepartment) {
                            if (search.trim()) {
                                handleSearch(search, 0);
                            } else {
                                fetchPaginatedEmployees(0, pageSize, selectedSort, direction);
                            }
                        }
                    }}
                >

                    <option value="firstName">First Name</option>
                    <option value="salary">Salary</option>
                    <option value="department">Department</option>
                    <option value="id">Employee ID</option>
                </select>
            </div>
            {/* Employee Table */}
            {!loading && (  //  After fetching , employee table appears
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>First Name</th>
                            <th>Last Name</th>
                            <th>Department</th>
                            <th>Salary</th>
                            <th>Email</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>
                        {displayedEmployees.map((employee) => (
                            <tr key={employee.id}>
                                <td>{employee.id}</td>
                                <td>{employee.firstName}</td>
                                <td>{employee.lastName}</td>
                                <td>{employee.department}</td>
                                <td>₹{employee.salary}</td>
                                <td>{employee.email}</td>
                                <td>       {/* Edit and Delete buttons only Admin access */}
                                    {isAdmin && (
                                        <>
                                            <button onClick={() => setEditId(employee.id)}>
                                                Edit
                                            </button>

                                            <button
                                                onClick={() => handleDeleteEmployee(employee.id)}
                                            >
                                                Delete
                                            </button>
                                        </>
                                    )}
                                    <button
                                        type="button"
                                        onClick={() => setSelectedEmployee(employee)}
                                    >
                                        View Details
                                    </button>
                                </td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            )}

            {/* View Employees*/}
            {selectedEmployee && (
                <div className="employee-modal-overlay">
                    <div className="employee-profile-card">

                        <button
                            className="modal-close"
                            onClick={() => setSelectedEmployee(null)}
                        >
                            &times;
                        </button>

                        <div className="profile-header">

                            <div className="profile-avatar">
                                {selectedEmployee.firstName?.charAt(0).toUpperCase()}
                                {selectedEmployee.lastName?.charAt(0).toUpperCase()}
                            </div>

                            <h2>
                                {selectedEmployee.firstName} {selectedEmployee.lastName}
                            </h2>

                            <p>{selectedEmployee.department} Department</p>

                        </div>

                        <div className="profile-details">

                            <div className="profile-detail">
                                <span>Employee ID</span>
                                <strong>{selectedEmployee.id}</strong>
                            </div>

                            <div className="profile-detail">
                                <span>Email Address</span>
                                <strong>{selectedEmployee.email}</strong>
                            </div>

                            <div className="profile-detail">
                                <span>Department</span>
                                <strong>{selectedEmployee.department}</strong>
                            </div>

                            <div className="profile-detail">
                                <span>Salary</span>
                                <strong>₹{selectedEmployee.salary}</strong>
                            </div>

                        </div>

                        <button
                            className="profile-close-btn"
                            onClick={() => setSelectedEmployee(null)}
                        >
                            Close Profile
                        </button>

                    </div>
                </div>
            )}

            {/* Pagination : Hidden when user selects department from department option   */}

            {!selectedDepartment && <div className="pagination">
                <button
                    onClick={() => {
                        if (search.trim()) {
                            handleSearch(search, currentPage - 1);
                        } else {
                            fetchPaginatedEmployees(currentPage - 1, pageSize);
                        }
                    }}
                    disabled={currentPage === 0}
                >
                    Previous
                </button>

                <span>Page {currentPage + 1} of {totalPages === 0 ? totalPages + 1 : totalPages}</span>

                <button
                    onClick={() => {
                        if (search.trim()) {
                            handleSearch(search, currentPage + 1);
                        } else {
                            fetchPaginatedEmployees(currentPage + 1, pageSize);
                        }
                    }}
                    disabled={currentPage >= totalPages - 1}
                >
                    Next
                </button>
            </div>}

        </section>
    );
}

export default EmployeeList;

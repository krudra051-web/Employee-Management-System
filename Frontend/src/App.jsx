
import { useState, useEffect } from 'react';
import './App.css'
import EmployeeList from './components/EmployeeList';
import Login from './components/Login';
import { clearBasicAuth, getEmployeeStatistics, getAllEmployees } from './Services/EmployeeService';
import DepartmentChart from './components/DepartmentChart';


function App() {
    const [isLoggedIn, setIsLoggedIn] = useState(false);
    const [employees, setEmployees] = useState([]);
    const [currentUser, setCurrentUser] = useState(null);
    const [activePage, setActivePage] = useState('Dashboard');
    const [allEmployees, setAllEmployees] = useState([])
    const [statistics, setStatistics] = useState({
        totalEmployees: 0,
        totalDepartments: 0,
        averageSalary: 0,
        highestSalary: 0
    });
    const [error, setError] = useState('');
    const [selectedDepartment, setSelectedDepartment] = useState('');

    // to fetch statistics from backend API
    const fetchStatistics = async () => {
        setError('')
        try {
            const response = await getEmployeeStatistics(); // calls API to fetch response
            setStatistics(response.data.data);  // setting statistics based on employees available in employee DB 
        } catch (error) {
            console.error("Error fetching statistics:", error);
            setError("Loading Please Wait.. ")
        }
    }

    // fetching all employee data from DB server, by calling it we update employees data in Departments 
    async function fetchEmployees() {
        try {
            const response = await getAllEmployees();  // send request to API to fetch json response
            const data = response.data.data;   // actual data from actual response
            setAllEmployees(data); // add employees in allEmployees to update Departments Data
        } catch (error) {
            console.error("Error fetching employees:", error);
            setError("Error fetching employees, Please Try Again"); // show Friendly error message
        }
    }

    const refreshDepartmentData = async () => {
        await fetchEmployees();
    };


    const handleLogout = () => {
        clearBasicAuth();   // user credentials are removed during logout
        setEmployees([]);
        setIsLoggedIn(false);
        setCurrentUser(null);
    };



    // to call and update employee statistics on UI. It executes when component loads
    useEffect(() => {
        if (isLoggedIn) {  // when user login in successfully then it call function (true)
            fetchStatistics();
            alert("Welcome to Employee Management System");
        }
    }, [isLoggedIn]);

    // Load all employees and set allEmployees state when user clicks on Departments Option 
    useEffect(() => {
        if (isLoggedIn && activePage === 'Departments') {
            fetchEmployees();
        }
    }, [isLoggedIn, activePage]);

    // Intially when user starts application. isLoggedIn is false so login page appears. after successful login --> IsLoggedIn changes to true
    if (!isLoggedIn) {
        return (
            <Login
                onLogin={(user) => {   // to store user in App.jsx from Login.jsx (function is called in Login.jsx)
                    setCurrentUser(user);   // current user who logged in Application
                    setIsLoggedIn(true);
                }}
            />
        );
    }


    return (
        <div className="app">

            <aside className="sidebar">
                <h2>EMS</h2>
                <p className="menu-title">MAIN MENU</p>

                <p
                    className={activePage === 'Dashboard' ? 'active' : ''}
                    onClick={() => setActivePage('Dashboard')}
                >
                    Dashboard
                </p>

                <p
                    className={activePage === 'Employees' ? 'active' : ''}
                    onClick={() => setActivePage('Employees')}
                >
                    Employees
                </p>

                <p
                    className={activePage === 'Departments' ? 'active' : ''}
                    onClick={() => setActivePage('Departments')}
                >
                    Departments
                </p>

                <p>Settings</p>
            </aside>

            <main className="main-content">

                <header>
                    <h1>{activePage}</h1>
                    <p> Welcome, {currentUser?.username}! {' '}
                        Role: {currentUser?.roles?.find(role => role.startsWith('ROLE_'))?.replace('ROLE_', '')}
                    </p>

                    <button onClick={handleLogout}>
                        Logout
                    </button>
                </header>
                {error && <p className='error-message'> {error}</p>}
                {activePage === 'Dashboard' && (
                    <section className="stats">

                        <div className="stat-card">
                            <p>Total Employees</p>
                            <h2>{statistics.totalEmployees}</h2>
                        </div>

                        <div className="stat-card">
                            <p>Departments</p>
                            <h2>{statistics.totalDepartments}</h2>
                        </div>

                        <div className="stat-card">
                            <p>Average Salary</p>
                            <h2>₹{statistics.averageSalary.toFixed(2)}</h2>
                        </div>

                        <div className="stat-card">
                            <p>Highest Salary</p>
                            <h2>₹{statistics.highestSalary.toFixed(2)}</h2>
                        </div>

                    </section>
                )}

                {activePage === 'Employees' && (
                    <EmployeeList
                        employees={employees}
                        setEmployees={setEmployees}
                        isAdmin={currentUser?.roles?.includes('ROLE_ADMIN')}
                        refreshStatistics={fetchStatistics}
                        refreshDepartmentData={refreshDepartmentData}
                        selectedDepartment={selectedDepartment}
                        allEmployees={allEmployees}
                        onClearDepartment={() => setSelectedDepartment('')}
                    />
                )}

                {activePage === 'Departments' && (
                    <DepartmentChart
                        employees={allEmployees}
                        onDepartmentClick={(department) => {
                            setSelectedDepartment(department);
                            setActivePage('Employees'); // When user select any department in Departments option then it will redirect Employee Section
                        }}
                    />
                )}
            </main>
        </div>
    );
}

export default App;

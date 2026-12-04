import { PieChart, Pie, Cell, Tooltip, Legend, ResponsiveContainer } from 'recharts';

function DepartmentChart({ employees, onDepartmentClick }) {

    const departmentData = Object.values(
        employees.reduce((acc, employee) => {
            const department = employee.department;

            if (!acc[department]) {
                acc[department] = {
                    name: department,
                    value: 0
                };
            }

            acc[department].value++;

            return acc;
        }, {})
    );

    const COLORS = [
        '#4F46E5',
        '#06B6D4',
        '#10B981',
        '#F59E0B',
        '#EF4444',
        '#8B5CF6'
    ];

    const totalDepartments = departmentData.length;

    const totalEmployees = employees.length;

    const highestDepartment = departmentData.reduce(
        (max, current) =>
            current.value > max.value ? current : max,
        { name: 'N/A', value: 0 }
    );
    return (
        <>
            <div className="department-summary">

                <div className="department-card">
                    <h3>Total Departments</h3>
                    <h2>{totalDepartments}</h2>
                </div>

                <div className="department-card">
                    <h3>Total Employees</h3>
                    <h2>{totalEmployees}</h2>
                </div>

                <div className="department-card">
                    <h3>Largest Department</h3>
                    <h2>{highestDepartment.name}</h2>
                    <p>{highestDepartment.value} Employees</p>
                </div>

            </div>
            <div className="department-chart">
                <h2>Department-wise Employee Distribution</h2>

                {departmentData.length === 0 ? (
                    <p>No department data available.</p>
                ) : (
                    <ResponsiveContainer width="100%" height={350}>
                        <PieChart>
                            <Pie
                                data={departmentData}
                                dataKey="value"
                                nameKey="name"
                                cx="50%"
                                cy="50%"
                                outerRadius={120}
                                label
                            >
                                {departmentData.map((entry, index) => (
                                    <Cell
                                        key={entry.name}
                                        fill={COLORS[index % COLORS.length]}
                                    />
                                ))}
                            </Pie>

                            <Tooltip />
                            <Legend />
                        </PieChart>
                    </ResponsiveContainer>
                )}
            </div>

            <div className="department-table">
                <h2>Department-wise Employee Count</h2>

                <table>
                    <thead>
                        <tr>
                            <th>Department</th>
                            <th>Number of Employees</th>
                        </tr>
                    </thead>

                    <tbody>
                        {departmentData.map((department) => (
                            <tr key={department.name}>
                                <td>
                                    <button
                                        className="department-link"
                                        onClick={() => onDepartmentClick(department.name)}
                                    >
                                        {department.name}
                                    </button>
                                </td>
                                <td>{department.value}</td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            </div>
        </>
    );
}

export default DepartmentChart;
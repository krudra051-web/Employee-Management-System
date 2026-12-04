package m.jsp.Employee.Management.System.dto;

public class EmployeeStatistics {
	private long totalEmployees;
	private long totalDepartments;
	private double averageSalary;
	private double highestSalary;

	public EmployeeStatistics(long totalEmployees, long totalDepartments, double averageSalary, double highestSalary) {
		super();
		this.totalEmployees = totalEmployees;
		this.totalDepartments = totalDepartments;
		this.averageSalary = averageSalary;
		this.highestSalary = highestSalary;
	}

	public long getTotalEmployees() {
		return totalEmployees;
	}

	public void setTotalEmployees(long totalEmployees) {
		this.totalEmployees = totalEmployees;
	}

	public long getTotalDepartments() {
		return totalDepartments;
	}

	public void setTotalDepartments(long totalDepartments) {
		this.totalDepartments = totalDepartments;
	}

	public double getAverageSalary() {
		return averageSalary;
	}

	public void setAverageSalary(double averageSalary) {
		this.averageSalary = averageSalary;
	}

	public double getHighestSalary() {
		return highestSalary;
	}

	public void setHighestSalary(double highestSalary) {
		this.highestSalary = highestSalary;
	}

}

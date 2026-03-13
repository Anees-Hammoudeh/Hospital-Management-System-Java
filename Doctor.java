// Anis DarHammouda 1230834 Lec:3 Lab:4

public class Doctor implements Comparable<Doctor>{
	private String doctorId;
	private String name;
	private String specialty;
	private String degree;
	private double baseSalary;
	private double overtimeHours;
	private double overtimeRate;
	private Department department;
	
	public Doctor() {
 
	}

	public Doctor(String doctorId, String name, String specialty, String degree, double baseSalary,
			double overtimeHours, double overtimeRate, Department department) {
		this.doctorId = doctorId;
		this.name = name;
		this.specialty = specialty;
		this.degree = degree;
		this.baseSalary = baseSalary;
		this.overtimeHours = overtimeHours;
		this.overtimeRate = overtimeRate;
		setDepartment(department);
	}
	
	
	public String getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSpecialty() {
		return specialty;
	}

	public void setSpecialty(String specialty) {
		this.specialty = specialty;
	}

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

	public double getBaseSalary() {
		return baseSalary;
	}

	public void setBaseSalary(double baseSalary) {
		this.baseSalary = baseSalary;
	}

	public double getOvertimeHours() {
		return overtimeHours;
	}

	public void setOvertimeHours(double overtimeHours) {
		this.overtimeHours = overtimeHours;
	}

	public double getOvertimeRate() {
		return overtimeRate;
	}

	public void setOvertimeRate(double overtimeRate) {
		this.overtimeRate = overtimeRate;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		if(this.department != null){
			this.department.getDoctors().remove(this);
		}
		this.department = department;
		this.department.getDoctors().add(this);
	}

	public double calculateSalary() {
		if(degree.equalsIgnoreCase("bachelor"))
			return baseSalary + 0.1*baseSalary + calculateOvertimePay();
		else if(degree.equalsIgnoreCase("master"))
			return baseSalary + 0.2*baseSalary + calculateOvertimePay();
		else if(degree.equalsIgnoreCase("phD"))
			return baseSalary + 0.3*baseSalary + calculateOvertimePay();
		else {
			System.out.println("invalid degree");
			return baseSalary + calculateOvertimePay();
		}
		
	}
	public double calculateOvertimePay() {
		return overtimeHours*overtimeRate;
	}
	@Override
	public String toString() {
		return "Doctor [doctorId=" + doctorId + ", name=" + name + ", specialty=" + specialty + ", degree=" + degree
				+ ", baseSalary=" + baseSalary + ", overtimeHours=" + overtimeHours + ", overtimeRate=" + overtimeRate
				+" department name: "+ department.getName() + " department ID: "+ department.getDepartmentId() + "]";
	}
	@Override
	public int compareTo(Doctor o) {
		if(this.calculateSalary() > o.calculateSalary())
			return 1;
		else if(this.calculateSalary() < o.calculateSalary())
			return -1;
		else
			return 0;
	}
	

}

// Anis DarHammouda 1230834 Lec:3 Lab:4

import java.util.*;
public abstract class PatientBase implements Billable,Comparable<PatientBase>{
	private String patientId;
	private String name;
	private int age;
	private String medicalHistory;
	private Department department;
	private ArrayList<HospitalService> services = new ArrayList<>();
	
	
	public PatientBase() {

	}
	
	public PatientBase(String patientId, String name, int age, String medicalHistory, Department department) {
		this.patientId = patientId;
		this.name = name;
		setAge(age);
		this.medicalHistory = medicalHistory;
		setDepartment(department);
		
	}
	
	public String getPatientId() {
		return patientId;
	}

	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if(age < 0)
			this.age = 0;
		else 
			this.age = age;
	}

	public String getMedicalHistory() {
		return medicalHistory;
	}

	public void setMedicalHistory(String medicalHistory) {
		this.medicalHistory = medicalHistory;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		if(this.department != null){
			this.department.getPatients().remove(this);
		}
		this.department = department;
		this.department.getPatients().add(this);
	}

	public ArrayList<HospitalService> getServices() {
		return services;
	}

	public void setServices(ArrayList<HospitalService> services) {
		this.services = services;
	}

	@Override
	public abstract double calculateBill();

	@Override
	public String toString() {
		String res; // result of toString
		res = "PatientBase [patientId=" + patientId + ", name=" + name + ", age=" + age + ", medicalHistory="
				+ medicalHistory + ", department name: " + department.getName() +" departmenet ID:"+ department.getDepartmentId() + ", Hospital services: ";
				for(int i = 0;i < services.size();i++)
					res += "\nservice name:" + services.get(i).getServiceName() + " service cost =" + services.get(i).getServiceCost();
		return res + "]";
	}
	@Override
	public int compareTo(PatientBase o) {
		if(calculateBill() > o.calculateBill())
			return 1;
		else if(calculateBill() < o.calculateBill())
			return -1;
		else 
			return 0;
	}
	

}

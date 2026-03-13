// Anis DarHammouda 1230834 Lec:3 Lab:4

import java.util.*;
public class Department {
	private String departmentId;
	private String name;
	private ArrayList<Doctor> doctors = new ArrayList<>();
	private ArrayList<PatientBase> patients= new ArrayList<>();
	
	public Department() {
		
	}

	public Department(String departmentId, String name) {
		this.departmentId = departmentId;
		this.name = name;
	}
	
	
	public String getDepartmentId() {
		return departmentId;
	}


	public void setDepartmentId(String departmentId) {
		this.departmentId = departmentId;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public ArrayList<Doctor> getDoctors() {
		return doctors;
	}


	public void setDoctors(ArrayList<Doctor> doctors) {
		this.doctors = doctors;
	}
	
	public ArrayList<PatientBase> getPatients() {
		return patients;
	}

	public void setPatients(ArrayList<PatientBase> patients) {
		this.patients = patients;
	}

	public void addDoctor(Doctor doctor) {
		doctor.setDepartment(this);
		// setDepartment method will adding the doctor to doctors ArrayList
	}
	public void addPatient(PatientBase patient ) {
		patient.setDepartment(this);
		// setDepartment method will adding the patient to patients ArrayList
	}
	@Override
	public String toString() {
		String result;
		result = "Department [departmentId=" + departmentId + ", name=" + name + ", doctors: ";
		for(int i = 0;i < this.getDoctors().size();i++)
			result += "\n" + this.getDoctors().get(i).toString();
		result += "\npatients:";
		for(int i = 0; i < this.getPatients().size();i++)
			result += "\n" + this.getPatients().get(i).toString();
		return result + "]";
	}
	
	
}

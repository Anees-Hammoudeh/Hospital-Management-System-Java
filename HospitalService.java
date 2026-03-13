// Anis DarHammouda 1230834 Lec:3 Lab:4

public class HospitalService {
	private String serviceName;
	private double serviceCost;
	private PatientBase patient;
	
	
	public HospitalService() {

	}
	

	public HospitalService(String serviceName, double serviceCost, PatientBase patient) {
		this.serviceName = serviceName;
		this.serviceCost = serviceCost;
		setPatient(patient);
	}


	public String getServiceName() {
		return serviceName;
	}



	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public double getServiceCost() {
		return serviceCost;
	}

	public void setServiceCost(double serviceCost) {
		this.serviceCost = serviceCost;
	}

	public PatientBase getPatient() {
		return patient;
		
	}

	public void setPatient(PatientBase patient) {
		if(this.patient != null)
			this.patient.getServices().remove(this);
		this.patient = patient;
		patient.getServices().add(this); // to add the service to services ArryList in the patient
	}



	@Override
	public String toString() {
		return "HospitalService [serviceName=" + serviceName + ", serviceCost=" + serviceCost + ", patient name: " + patient.getName() 
		+ " patient ID: " + patient.getPatientId() + " patient age = " + patient.getAge() + " patient midecal history: " + patient.getMedicalHistory()
		+ " patient department name: " + patient.getDepartment().getName() + " patient department ID:" + patient.getDepartment().getDepartmentId()
				+ "]";
	}
	
	
}

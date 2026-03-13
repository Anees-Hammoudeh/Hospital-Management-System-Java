// Anis DarHammouda 1230834 Lec:3 Lab:4

public class EmergencyPatient extends PatientBase{
	private double emergencyFee;
	
	
	public EmergencyPatient() {

	}
	
	public EmergencyPatient(String patientId, String name, int age, String medicalHistory, Department department,double emergencyFee) {
		super(patientId, name, age, medicalHistory, department);
		this.emergencyFee = emergencyFee;
	}

	public double getEmergencyFee() {
		return emergencyFee;
	}

	public void setEmergencyFee(double emergencyFee) {
		this.emergencyFee = emergencyFee;
	}

	@Override
	public double calculateBill() {
		double totalServicesCosts = 0;
		for(int i = 0;i < super.getServices().size();i++)
			totalServicesCosts = totalServicesCosts + super.getServices().get(i).getServiceCost();
		return emergencyFee + totalServicesCosts * (1 + TAX_RATE);
		
	}

}

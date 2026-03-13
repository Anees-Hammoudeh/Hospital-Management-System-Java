// Anis DarHammouda 1230834 Lec:3 Lab:4
import java.util.*;

public class Driver {
	public static void main(String[] args) {
		ArrayList<PatientBase> patients = new ArrayList<>();
		Department d1 = new Department("001", "Emergency");
		Department d2 = new Department("010", "Heart");
		Department d3 = new Department("011", "bones");
		EmergencyPatient khaled = new EmergencyPatient("123", "Khaled",18, "diabetes", d1,120.0);
		EmergencyPatient fatima = new EmergencyPatient("321", "Fatima",22, "clean", d2,150.0);
		LongTermPatient jamela =  new LongTermPatient("456","Jamela",25, "Cardiac catheterization",d3,3, 80.0);
		patients.add(khaled);
		patients.add(fatima);
		patients.add(jamela);
		
		Doctor anees = new Doctor("0834", "Anees","heart", "master", 15000.0,3.0,60.0,d2);
		Doctor mohammad = new Doctor("987", "Mohammad","Xray", "phD", 12000.0,2.0,4.0,d1);
		ArrayList<Doctor> doctors = new ArrayList<>();
		doctors.add(anees);
		doctors.add(mohammad);
		
		ArrayList<HospitalService> services = new ArrayList<>();
		services.add(new HospitalService("X-ray", 50.0,patients.get(0)));
		services.add(new HospitalService("lap tests", 230.0,patients.get(1)));
		services.add(new HospitalService("MRI", 800.0,patients.get(2)));
		generateBill(patients.get(2));

		Collections.sort(patients);
		sortDoctorsBySalary(doctors);
		for(int i = 0; i < doctors.size();i++) {
			System.out.println("Department name: " + doctors.get(i).getDepartment().getName() + "\ndoctor salary: " + doctors.get(i).calculateSalary());
			System.out.println();
		}
		for(int i = 0; i < patients.size();i++) {
			System.out.println("Patient name: " + patients.get(i).getName() + "\npatient age: " + patients.get(i).getAge());
			System.out.println();
		}
		System.out.println("the total sum of patients bills = " + calculateTotalPatientsBill(patients));

	}
	
	public static void sortDoctorsBySalary(ArrayList<Doctor> list) {
		Collections.sort(list);
	}
	public static double calculateTotalPatientsBill(ArrayList<PatientBase> list) {
		double total = 0;
		for(int i = 0; i < list.size();i++)
				total = total + list.get(i).calculateBill();
		return total;
	}
	public static void generateBill(PatientBase x) {
		System.out.println("Bill:\nID of patient: " + x.getPatientId() + "\npatient name: " + x.getName() + "\ntotal bill of the patient: " + x.calculateBill() + "\nBe well");
		System.out.println();
	}
	
}

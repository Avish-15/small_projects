package com.example.demo.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.HospitalManagementSystemApplication;
import com.example.demo.Repository.AppointmentRepository;
import com.example.demo.Repository.PatientRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Repository.doctorRepository;
import com.example.demo.entity.Appointment;
import com.example.demo.entity.Doctor;
import com.example.demo.entity.Patient;
import com.example.demo.entity.User;


@Service
public class Hospital_Management_SystemImp implements Hospital_Management_System_Service {

    private final HospitalManagementSystemApplication hospitalManagementSystemApplication;

	@Autowired
	public PatientRepository patrepo;
	
	@Autowired
	public doctorRepository docrepo;
	
	@Autowired
	public AppointmentRepository aptrepo;
	
	@Autowired
	public UserRepository userrepo;

    Hospital_Management_SystemImp(HospitalManagementSystemApplication hospitalManagementSystemApplication) {
        this.hospitalManagementSystemApplication = hospitalManagementSystemApplication;
    }

	@Override
	public User Finduser(String username, String password) {
		User validuser=userrepo.findByUsername(username);
		if(validuser!=null && validuser.getPassword().equals(password)) {
			return validuser;
		}
		
		return null;
	}

	@Override
	public boolean savePatient(Patient patient) {
		
		try {
			patrepo.save(patient);
			return true;
		}catch(Exception e) {
		    e.printStackTrace();
		    return false;
		}
				
	}

	@Override
	public List<Patient> getallPatients() {
		
		return patrepo.findAll();
	}

	@Override
	public List<Patient> getsearchedPatient(String keyword) {
		
		return patrepo.findByNameContainingIgnoreCaseOrDiagnosisContainingIgnoreCase(keyword, keyword);
	}

	@Override
	public List<Doctor> getallDoctors() {
		
		return docrepo.findAll();
	}

	@Override
	public Patient getPatientbyid(int id) {
		
		return patrepo.findById(id).orElseThrow();
	}

	@Override
	public Doctor getDoctorByid(Long id) {
		
		return docrepo.findById(id).orElseThrow();
	}

	@Override
	public boolean saveAppointment(Appointment appointment) {
		
		try {
			aptrepo.save(appointment);
			return true;
		}catch(Exception e) {
			e.printStackTrace();
			return false;
		}
		
	}

	@Override
	public List<Appointment> getallAppointment() {

		return aptrepo.findAll();
	}

	@Override
	public List<Appointment> getSearchedAppointments(LocalDateTime ldt) {
		
		return aptrepo.findByAppointmentdate(ldt);
	}

	
	
	
	
}

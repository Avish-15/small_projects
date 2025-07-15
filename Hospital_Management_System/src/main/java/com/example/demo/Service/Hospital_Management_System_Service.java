package com.example.demo.Service;

import java.time.LocalDateTime;
import java.util.List;

import com.example.demo.entity.Appointment;
import com.example.demo.entity.Doctor;
import com.example.demo.entity.Patient;
import com.example.demo.entity.User;

public interface Hospital_Management_System_Service {

	public User Finduser(String username,String password);
	
	public boolean savePatient(Patient patient);
	public List<Patient> getallPatients();
	public List<Patient> getsearchedPatient(String keyword);
	public Patient getPatientbyid(int id);
	
	public List<Doctor> getallDoctors();
	public Doctor getDoctorByid(Long id);
	
	public boolean saveAppointment(Appointment appointment);
	public List<Appointment> getallAppointment();
	public List<Appointment> getSearchedAppointments(LocalDateTime ldt);
}

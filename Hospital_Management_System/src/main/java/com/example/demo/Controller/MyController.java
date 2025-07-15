package com.example.demo.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Service.Hospital_Management_System_Service;
import com.example.demo.entity.Appointment;
import com.example.demo.entity.Doctor;
import com.example.demo.entity.Patient;
import com.example.demo.entity.User;

@Controller
public class MyController {

	@Autowired
	public Hospital_Management_System_Service hms;
	
	@GetMapping("/")
	public String openLogin(Model model) {
	    model.addAttribute("user",new User());     
		return "Login";	
	}
	
	@PostMapping("/loginform")
	public String submitlogin(@ModelAttribute("user")User user,Model model) {
		
		User Validuser=hms.Finduser(user.getUsername(),user.getPassword());
		if(Validuser!=null) {
			return "Home";
		}else {
			model.addAttribute("errormsg","Login Failed");
			return "Login";	
		}
	}
	
    @GetMapping("/add_patient")
	public String openaddpatient(Model model) {
    	
    	model.addAttribute("patient",new Patient());
    	return "Add_Patients";
    }
    
    @PostMapping("/add_patient_p")
	public String submitpatient(@ModelAttribute("patient")Patient patient,Model model) {
    	
    	boolean status=hms.savePatient(patient);
    	
    	if(status) {
    		model.addAttribute("successmsg","Patient add successfully");
    	}else {
    		model.addAttribute("errormsg","Patient not added");
    	}
    	return "Add_Patients";
    }
    
    @GetMapping("/show_patients")
    public String openallpatients(Model model) {
    	model.addAttribute("allpatients",hms.getallPatients());
    	return "Show_Patients";
    }
    
    @GetMapping("/patient_search")
    public String search(@RequestParam("keyword")String keyword,Model model) {
    	
    	List<Patient> searchPatient;
    	
    	if(keyword!=null && !keyword.trim().isEmpty()) {
    	    
    		searchPatient=hms.getsearchedPatient(keyword);
    	}else {
    		searchPatient=hms.getallPatients();
    	}
    	
    	model.addAttribute("allpatients",searchPatient);
    	
    	return "Show_Patients";
    }
    
    @GetMapping("/add_appointment")
    public String openaddappointment(Model model) {
    	model.addAttribute("patient",hms.getallPatients());
    	model.addAttribute("doctor",hms.getallDoctors());
    	model.addAttribute("appointment",new Appointment());
    	return "Take_Appointment";
    }
    
    @PostMapping("/add_appointment")
    public String submit_add_appointment(@RequestParam int patientid,@RequestParam Long doctorid,@RequestParam String reason,@RequestParam @DateTimeFormat(iso = ISO.DATE_TIME)LocalDateTime appointmentdate,@ModelAttribute("appointment")Appointment appointment,Model model ) {
    	Patient patient=hms.getPatientbyid(patientid);
    	Doctor doctor=hms.getDoctorByid(doctorid);
    	
    	appointment.setPatient(patient);
    	appointment.setDoctor(doctor);
    	appointment.setAppointmentdate(appointmentdate);
    	appointment.setReason(reason);
    	appointment.setStatus("Scheduled");
    	
        boolean status=hms.saveAppointment(appointment);
        
        if(status) {
        	model.addAttribute("successmsg","Appointment Confirmed");
        }else {
        	model.addAttribute("errormsg","Something went wrong");
        }
    	
    	return "Take_Appointment";
    }
    
    @GetMapping("/show_appointments")
    public String show_all_appoiments(Model model) {
   	   model.addAttribute("allAppointments",hms.getallAppointment());
       return "Show _Appointments";
    }
    
    @GetMapping("/search_appointment")
    public String search_appointment(@RequestParam("searchdate") @DateTimeFormat(iso = ISO.DATE_TIME)LocalDateTime appointmentdate,Model model) {
    	List<Appointment>appointments;
    	if(appointmentdate!=null) {
    		appointments=hms.getSearchedAppointments(appointmentdate);
    	}else {
    		appointments=hms.getallAppointment();
    	}
    	model.addAttribute("allAppointments",appointments);
    	       
    	return "Show _Appointments";
    }
}

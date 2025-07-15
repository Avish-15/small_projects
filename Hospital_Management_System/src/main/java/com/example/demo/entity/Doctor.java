package com.example.demo.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Doctor {

	@Id
	private long doc_id;
	private String doc_phoneno;
	private String name;
	private String specilization;
	
	@OneToMany(mappedBy = "doctor",cascade=CascadeType.ALL)
	private List<Appointment> appointments=new ArrayList<>();

	public long getDoc_id() {
		return doc_id;
	}

	public void setDoc_id(long doc_id) {
		this.doc_id = doc_id;
	}

	public String getDoc_phoneno() {
		return doc_phoneno;
	}

	public void setDoc_phoneno(String doc_phoneno) {
		this.doc_phoneno = doc_phoneno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSpecilization() {
		return specilization;
	}

	public void setSpecilization(String specilization) {
		this.specilization = specilization;
	}

	public List<Appointment> getAppointments() {
		return appointments;
	}

	public void setAppointments(List<Appointment> appointments) {
		this.appointments = appointments;
	}
	
	
}

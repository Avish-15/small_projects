package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Appointment;
import java.time.LocalDateTime;


public interface AppointmentRepository extends JpaRepository<Appointment,Integer>{
	
	List<Appointment> findByAppointmentdate(LocalDateTime appointmentdate);
	
}

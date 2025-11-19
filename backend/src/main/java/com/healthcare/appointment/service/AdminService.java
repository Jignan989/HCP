package com.healthcare.appointment.service;

import com.healthcare.appointment.dto.DoctorRequest;
import com.healthcare.appointment.dto.SpecialistRequest;
import com.healthcare.appointment.entity.*;
import com.healthcare.appointment.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {
    private static final String ADMIN_EMAIL = "admin@gmail.com";
    private static final String ADMIN_PASSWORD = "admin";

    private final SpecialistRepository specialistRepository;
    private final DoctorRepository doctorRepository;
    private final UserRepository userRepository;
    private final AppointmentRepository appointmentRepository;
    private final OrderRepository orderRepository;
    private final FeedbackRepository feedbackRepository;

    public AdminService(SpecialistRepository specialistRepository,
                        DoctorRepository doctorRepository,
                        UserRepository userRepository,
                        AppointmentRepository appointmentRepository,
                        OrderRepository orderRepository,
                        FeedbackRepository feedbackRepository) {
        this.specialistRepository = specialistRepository;
        this.doctorRepository = doctorRepository;
        this.userRepository = userRepository;
        this.appointmentRepository = appointmentRepository;
        this.orderRepository = orderRepository;
        this.feedbackRepository = feedbackRepository;
    }

    public boolean authenticate(String email, String password) {
        return ADMIN_EMAIL.equals(email) && ADMIN_PASSWORD.equals(password);
    }

    public Specialist addSpecialist(SpecialistRequest request) {
        Specialist specialist = new Specialist(request.getName(), request.getDescription());
        return specialistRepository.save(specialist);
    }

    public Doctor addDoctor(DoctorRequest request) {
        Optional<Specialist> specialistOptional = specialistRepository.findById(request.getSpecialistId());
        Specialist specialist = specialistOptional.orElse(null);
        Doctor doctor = new Doctor(request.getName(), request.getEmail(), request.getPhone(), request.getNotes(), specialist);
        return doctorRepository.save(doctor);
    }

    public List<Doctor> getDoctors() {
        return doctorRepository.findAll();
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public List<Appointment> getAppointments() {
        return appointmentRepository.findAll();
    }

    public List<Order> getOrders() {
        return orderRepository.findAll();
    }

    public List<Feedback> getFeedbacks() {
        return feedbackRepository.findAll();
    }

    public List<Specialist> getSpecialists() {
        return specialistRepository.findAll();
    }
}

package com.healthcare.appointment.service;

import com.healthcare.appointment.dto.AppointmentRequest;
import com.healthcare.appointment.dto.RegisterRequest;
import com.healthcare.appointment.dto.ChangePasswordRequest;
import com.healthcare.appointment.entity.Appointment;
import com.healthcare.appointment.entity.Doctor;
import com.healthcare.appointment.entity.User;
import com.healthcare.appointment.repository.AppointmentRepository;
import com.healthcare.appointment.repository.DoctorRepository;
import com.healthcare.appointment.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;

    public UserService(UserRepository userRepository,
                       DoctorRepository doctorRepository,
                       AppointmentRepository appointmentRepository) {
        this.userRepository = userRepository;
        this.doctorRepository = doctorRepository;
        this.appointmentRepository = appointmentRepository;
    }

    public User register(RegisterRequest request) {
        Optional<User> existingUser = userRepository.findByEmail(request.getEmail());
        if (existingUser.isPresent()) {
            throw new IllegalArgumentException("Email already registered");
        }
        User user = new User(request.getName(), request.getEmail(), request.getPassword(), request.getPhone());
        return userRepository.save(user);
    }

    public User login(String email, String password) {
        Optional<User> existingUser = userRepository.findByEmail(email);
        if (existingUser.isEmpty() || !existingUser.get().getPassword().equals(password)) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        return existingUser.get();
    }

    public Appointment bookAppointment(AppointmentRequest request) {
        Optional<User> userOptional = userRepository.findById(request.getUserId());
        Optional<Doctor> doctorOptional = doctorRepository.findById(request.getDoctorId());
        if (userOptional.isEmpty() || doctorOptional.isEmpty()) {
            throw new IllegalArgumentException("Invalid user or doctor");
        }
        Appointment appointment = new Appointment(userOptional.get(), doctorOptional.get(), request.getSlot(), "PENDING", request.getReason());
        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAppointments(Long userId) {
        return appointmentRepository.findByUserId(userId);
    }

    public User changePassword(ChangePasswordRequest request) {
        Optional<User> userOptional = userRepository.findById(request.getUserId());
        if (userOptional.isEmpty()) {
            throw new IllegalArgumentException("User not found");
        }
        User user = userOptional.get();
        if (!user.getPassword().equals(request.getCurrentPassword())) {
            throw new IllegalArgumentException("Current password does not match");
        }
        user.setPassword(request.getNewPassword());
        return userRepository.save(user);
    }

    public Optional<User> findById(Long userId) {
        return userRepository.findById(userId);
    }
}

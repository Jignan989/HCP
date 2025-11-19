package com.healthcare.appointment.controller;

import com.healthcare.appointment.dto.DoctorRequest;
import com.healthcare.appointment.dto.LoginRequest;
import com.healthcare.appointment.dto.ResponseMessage;
import com.healthcare.appointment.dto.SpecialistRequest;
import com.healthcare.appointment.entity.Appointment;
import com.healthcare.appointment.entity.Doctor;
import com.healthcare.appointment.entity.Feedback;
import com.healthcare.appointment.entity.Order;
import com.healthcare.appointment.entity.Specialist;
import com.healthcare.appointment.entity.User;
import com.healthcare.appointment.service.AdminService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/login")
    public ResponseEntity<ResponseMessage> login(@RequestBody LoginRequest request) {
        if (adminService.authenticate(request.getEmail(), request.getPassword())) {
            return ResponseEntity.ok(new ResponseMessage("Admin logged in"));
        }
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid admin credentials");
    }

    @PostMapping("/specialists")
    public Specialist addSpecialist(@RequestHeader("X-ADMIN-EMAIL") String email,
                                    @RequestHeader("X-ADMIN-PASSWORD") String password,
                                    @RequestBody SpecialistRequest request) {
        ensureAdmin(email, password);
        return adminService.addSpecialist(request);
    }

    @PostMapping("/doctors")
    public Doctor addDoctor(@RequestHeader("X-ADMIN-EMAIL") String email,
                            @RequestHeader("X-ADMIN-PASSWORD") String password,
                            @RequestBody DoctorRequest request) {
        ensureAdmin(email, password);
        return adminService.addDoctor(request);
    }

    @GetMapping("/doctors")
    public List<Doctor> getDoctors(@RequestHeader("X-ADMIN-EMAIL") String email,
                                   @RequestHeader("X-ADMIN-PASSWORD") String password) {
        ensureAdmin(email, password);
        return adminService.getDoctors();
    }

    @GetMapping("/users")
    public List<User> getUsers(@RequestHeader("X-ADMIN-EMAIL") String email,
                               @RequestHeader("X-ADMIN-PASSWORD") String password) {
        ensureAdmin(email, password);
        return adminService.getUsers();
    }

    @GetMapping("/specialists")
    public List<Specialist> getSpecialists(@RequestHeader("X-ADMIN-EMAIL") String email,
                                           @RequestHeader("X-ADMIN-PASSWORD") String password) {
        ensureAdmin(email, password);
        return adminService.getSpecialists();
    }

    @GetMapping("/appointments")
    public List<Appointment> getAppointments(@RequestHeader("X-ADMIN-EMAIL") String email,
                                             @RequestHeader("X-ADMIN-PASSWORD") String password) {
        ensureAdmin(email, password);
        return adminService.getAppointments();
    }

    @GetMapping("/orders")
    public List<Order> getOrders(@RequestHeader("X-ADMIN-EMAIL") String email,
                                 @RequestHeader("X-ADMIN-PASSWORD") String password) {
        ensureAdmin(email, password);
        return adminService.getOrders();
    }

    @GetMapping("/feedbacks")
    public List<Feedback> getFeedbacks(@RequestHeader("X-ADMIN-EMAIL") String email,
                                       @RequestHeader("X-ADMIN-PASSWORD") String password) {
        ensureAdmin(email, password);
        return adminService.getFeedbacks();
    }

    private void ensureAdmin(String email, String password) {
        if (!adminService.authenticate(email, password)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Admin credentials required");
        }
    }
}

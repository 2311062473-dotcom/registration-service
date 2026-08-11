package com.example.registrationservice.controller;

import com.example.registrationservice.dto.RegistrationRequestDTO;
import com.example.registrationservice.entity.Registration;
import com.example.registrationservice.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/registrations")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping
    public ResponseEntity<Registration> register(@Valid @RequestBody RegistrationRequestDTO request) {
        Registration result = registrationService.registerCourse(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Registration> cancel(@PathVariable Long id) {
        Registration result = registrationService.cancelRegistration(id);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Registration>> getByStudent(@PathVariable Long studentId) {
        List<Registration> list = registrationService.getRegistrationsByStudent(studentId);
        return ResponseEntity.ok(list);
    }
}
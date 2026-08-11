package com.example.registrationservice.service;

import com.example.registrationservice.client.CourseClient;
import com.example.registrationservice.dto.RegistrationRequestDTO;
import com.example.registrationservice.entity.Registration;
import com.example.registrationservice.repository.RegistrationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final CourseClient courseClient;

    public RegistrationService(RegistrationRepository registrationRepository, CourseClient courseClient) {
        this.registrationRepository = registrationRepository;
        this.courseClient = courseClient;
    }

    @Transactional
    public Registration registerCourse(RegistrationRequestDTO request) {
        boolean isAlreadyRegistered = registrationRepository.existsByStudentIdAndCourseIdAndTrangThai(
                request.getStudentId(), request.getCourseId(), "DA_DANG_KY");
        if (isAlreadyRegistered) {
            throw new RuntimeException("Sinh vien da dang ky mon hoc nay roi");
        }

        courseClient.reserveSeat(request.getCourseId());

        Registration registration = new Registration();
        registration.setStudentId(request.getStudentId());
        registration.setCourseId(request.getCourseId());
        registration.setTrangThai("DA_DANG_KY");
        registration.setNgayDangKy(LocalDateTime.now());

        return registrationRepository.save(registration);
    }

    @Transactional
    public Registration cancelRegistration(Long registrationId) {
        Registration registration = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new RuntimeException("Khong tim thay ban ghi dang ky id = " + registrationId));

        if ("DA_HUY".equals(registration.getTrangThai())) {
            throw new RuntimeException("Dang ky nay da duoc huy truoc do");
        }

        courseClient.releaseSeat(registration.getCourseId());

        registration.setTrangThai("DA_HUY");
        return registrationRepository.save(registration);
    }

    public List<Registration> getRegistrationsByStudent(Long studentId) {
        return registrationRepository.findByStudentId(studentId);
    }
}
package com.example.maintanence_tracker.service;

import com.example.maintanence_tracker.dto.AssignStaffDTO;
import com.example.maintanence_tracker.dto.RequestCreateDTO;
import com.example.maintanence_tracker.dto.StatusUpdateDTO;
import com.example.maintanence_tracker.model.*;
import com.example.maintanence_tracker.repo.RequestRepository;
import com.example.maintanence_tracker.repo.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class RequestService {
    private final RequestRepository reqRepo;
    private final UserRepository userRepo;

    public RequestService(RequestRepository reqRepo, UserRepository userRepo) {
        this.reqRepo = reqRepo; this.userRepo = userRepo;
    }

    @Transactional
    public Request create(RequestCreateDTO dto) {
        User tenant = userRepo.findById(dto.tenantId())
                .orElseThrow(() -> new NoSuchElementException("Tenant not found"));
        Request r = Request.builder()
                .title(dto.title())
                .description(dto.description())
                .category(dto.category())
                .status(Status.PENDING)
                .tenant(tenant)
                .build();
        return reqRepo.save(r);
    }

    public List<Request> listAll() { return reqRepo.findAll(); }

    public List<Request> listByTenant(Long tenantId) { return reqRepo.findByTenant_Id(tenantId); }

    public List<Request> listByStaff(Long staffId) { return reqRepo.findByAssignedStaff_Id(staffId); }

    public Optional<Request> get(Long id) { return reqRepo.findById(id); }

    @Transactional
    public Request assign(Long id, AssignStaffDTO dto) {
        Request r = reqRepo.findById(id).orElseThrow();
        User staff = userRepo.findById(dto.staffId())
                .orElseThrow(() -> new NoSuchElementException("Staff not found"));
        if (!Role.STAFF.name().equals(staff.getRole())) throw new IllegalStateException("User is not STAFF");
        r.setAssignedStaff(staff);
        if (r.getStatus() == Status.PENDING) r.setStatus(Status.IN_PROGRESS);
        return r;
    }

    @Transactional
    public Request updateStatus(Long id, StatusUpdateDTO dto) {
        Request r = reqRepo.findById(id).orElseThrow();
        r.setStatus(dto.status());
        return r;
    }
}

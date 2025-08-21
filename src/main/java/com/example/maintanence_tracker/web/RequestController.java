package com.example.maintanence_tracker.web;

import com.example.maintanence_tracker.dto.*;
import com.example.maintanence_tracker.model.*;
import com.example.maintanence_tracker.service.RequestService;
import com.example.maintanence_tracker.repo.RequestRepository;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.*;

@RestController @RequestMapping("/api/requests")
@CrossOrigin(
        origins = "http://localhost:5173",
        allowCredentials = "true"
)
public class RequestController {
    private final RequestService service;
    private final RequestRepository repo;

    public RequestController(RequestService service, RequestRepository repo) {
        this.service = service; this.repo = repo;
    }

    @PostMapping
    public Request create(@Valid @RequestBody RequestCreateDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<Request> all(@RequestParam(required=false) Status status,
                             @RequestParam(required=false) Category category) {
        if (status != null) return repo.findByStatus(status);
        if (category != null) return repo.findByCategory(category);
        return service.listAll();
    }

    @GetMapping("/{id}")
    public Request one(@PathVariable Long id) { return service.get(id).orElseThrow(); }

    @GetMapping("/my")
    public List<Request> my(@RequestParam Long tenantId) { return service.listByTenant(tenantId); }

    @GetMapping("/assigned")
    public List<Request> assigned(@RequestParam Long staffId) { return service.listByStaff(staffId); }

    @PutMapping("/{id}/assign")
    public Request assign(@PathVariable Long id, @RequestBody @Valid AssignStaffDTO dto) {
        return service.assign(id, dto);
    }

    @PutMapping("/{id}/status")
    public Request status(@PathVariable Long id, @RequestBody @Valid StatusUpdateDTO dto) {
        return service.updateStatus(id, dto);
    }
}

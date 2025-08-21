package com.example.maintanence_tracker.repo;

import com.example.maintanence_tracker.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RequestRepository extends JpaRepository<Request, Long> {
    List<Request> findByTenant_Id(Long tenantId);
    List<Request> findByAssignedStaff_Id(Long staffId);
    List<Request> findByStatus(Status status);
    List<Request> findByCategory(Category category);
}

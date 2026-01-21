package com.example.changeorder.repo;

import com.example.changeorder.domain.ChangeRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ChangeRequestRepository
        extends JpaRepository<ChangeRequest, UUID> {
}

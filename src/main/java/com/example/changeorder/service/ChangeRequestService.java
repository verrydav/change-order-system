 package com.example.changeorder.service;

import com.example.changeorder.domain.ChangeRequest;
import com.example.changeorder.domain.ChangeRequestStatus;
import com.example.changeorder.domain.Priority;
import com.example.changeorder.repo.ChangeRequestRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.UUID;

@Service
public class ChangeRequestService {

    private final ChangeRequestRepository repo;

    public ChangeRequestService(ChangeRequestRepository repo) {
        this.repo = repo;
    }

    public ChangeRequest create(String title, String description, String requesterEmail, Priority priority) {
        ChangeRequest cr = new ChangeRequest();
        cr.setId(UUID.randomUUID());
        cr.setTitle(title);
        cr.setDescription(description);
        cr.setRequesterEmail(requesterEmail);
        cr.setPriority(priority);
        cr.setStatus(ChangeRequestStatus.SUBMITTED);

        OffsetDateTime now = OffsetDateTime.now();
        cr.setCreatedAt(now);
        cr.setUpdatedAt(now);

        return repo.save(cr);
    }

    public Iterable<ChangeRequest> list() {
        return repo.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    public ChangeRequest getOrThrow(UUID id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("ChangeRequest not found: " + id));
    }
}   


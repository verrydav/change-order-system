package com.example.changeorder.web;

import com.example.changeorder.domain.ChangeRequest;
import com.example.changeorder.domain.Priority;
import com.example.changeorder.service.ChangeRequestService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@RestController
@RequestMapping("/api/change-requests")
public class ChangeRequestController {

    private final ChangeRequestService service;

    public ChangeRequestController(ChangeRequestService service) {
        this.service = service;
    }

    // POST /api/change-requests
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ChangeRequest create(@Valid @RequestBody CreateChangeRequestRequest req) {
        return service.create(req.title(), req.description(), req.requesterEmail(), req.priority());
    }

    // GET /api/change-requests
    @GetMapping
    public Iterable<ChangeRequest> list() {
        return service.list();
    }

    // GET /api/change-requests/{id}
    @GetMapping("/{id}")
    public ChangeRequest get(@PathVariable UUID id) {
        return service.getOrThrow(id);
    }
public record CreateChangeRequestRequest(
        @NotBlank(message = "title is required")
        @Size(max = 120, message = "title must be 120 characters or less")
        String title,

        @NotBlank(message = "description is required")
        @Size(max = 4000, message = "description must be 4000 characters or less")
        String description,

        @NotBlank(message = "requesterEmail is required")
        @Email(message = "requesterEmail must be a valid email address")
        String requesterEmail,

        @NotNull(message = "priority is required")
        Priority priority
) {}
}

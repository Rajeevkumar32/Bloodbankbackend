package com.example.demo.controller;

import com.example.demo.model.BloodRequest;
import com.example.demo.service.BloodRequestService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/blood-requests")
public class BloodRequestController {

    private final BloodRequestService bloodRequestService;

    @Autowired
    public BloodRequestController(BloodRequestService bloodRequestService) {
        this.bloodRequestService = bloodRequestService;
    }

    @PostMapping
    public ResponseEntity<BloodRequest> createBloodRequest(@RequestBody BloodRequest bloodRequest) {
        BloodRequest savedRequest = bloodRequestService.saveBloodRequest(bloodRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRequest);
    }

    @GetMapping
    public ResponseEntity<List<BloodRequest>> getAllBloodRequests() {
        List<BloodRequest> requests = bloodRequestService.getAllBloodRequests();
        return ResponseEntity.ok(requests);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBloodRequestById(@PathVariable Long id) {
        Optional<BloodRequest> request = bloodRequestService.getBloodRequestById(id);
        
        if (request.isPresent()) {
            return ResponseEntity.ok(request.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/bloodGroup/{bloodGroup}")
    public ResponseEntity<List<BloodRequest>> getBloodRequestsByBloodGroup(@PathVariable String bloodGroup) {
        List<BloodRequest> requests = bloodRequestService.getBloodRequestsByBloodGroup(bloodGroup);
        return ResponseEntity.ok(requests);
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<List<BloodRequest>> getBloodRequestsByLocation(@PathVariable String location) {
        List<BloodRequest> requests = bloodRequestService.getBloodRequestsByLocation(location);
        return ResponseEntity.ok(requests);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<BloodRequest>> getBloodRequestsByStatus(@PathVariable String status) {
        List<BloodRequest> requests = bloodRequestService.getBloodRequestsByStatus(status);
        return ResponseEntity.ok(requests);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<List<BloodRequest>> getBloodRequestsByEmail(@PathVariable String email) {
        List<BloodRequest> requests = bloodRequestService.getBloodRequestsByEmail(email);
        return ResponseEntity.ok(requests);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateBloodRequest(@PathVariable Long id, @RequestBody BloodRequest bloodRequest) {
        Optional<BloodRequest> existingRequest = bloodRequestService.getBloodRequestById(id);
        
        if (existingRequest.isPresent()) {
            // Update request fields, but don't change the ID
            bloodRequest.setId(id);
            
            BloodRequest updatedRequest = bloodRequestService.saveBloodRequest(bloodRequest);
            return ResponseEntity.ok(updatedRequest);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateBloodRequestStatus(@PathVariable Long id, @RequestParam String status) {
        Optional<BloodRequest> updatedRequest = bloodRequestService.updateBloodRequestStatus(id, status);
        
        if (updatedRequest.isPresent()) {
            return ResponseEntity.ok(updatedRequest.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBloodRequest(@PathVariable Long id) {
        Optional<BloodRequest> existingRequest = bloodRequestService.getBloodRequestById(id);
        
        if (existingRequest.isPresent()) {
            bloodRequestService.deleteBloodRequest(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
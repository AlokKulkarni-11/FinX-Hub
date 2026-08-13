package com.wealthmap.controller;

import com.wealthmap.dto.request.EmergencyFundRequest;
import com.wealthmap.dto.request.RetirementRequest;
import com.wealthmap.dto.request.SipTrackerRequest;
import com.wealthmap.dto.response.EmergencyFundResponse;
import com.wealthmap.dto.response.RetirementResponse;
import com.wealthmap.dto.response.SipTrackerResponse;
import com.wealthmap.service.PlanningService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/planning")
@RequiredArgsConstructor
public class PlanningController {

    private final PlanningService planningService;

    // --- Emergency Fund ---

    @GetMapping("/emergency-fund")
    public ResponseEntity<EmergencyFundResponse> getEmergencyFund(Authentication authentication) {
        return ResponseEntity.ok(planningService.getEmergencyFund(authentication.getName()));
    }

    @PostMapping("/emergency-fund")
    public ResponseEntity<EmergencyFundResponse> saveEmergencyFund(
            @RequestBody EmergencyFundRequest request,
            Authentication authentication) {
        return ResponseEntity.ok(planningService.saveEmergencyFund(request, authentication.getName()));
    }

    // --- SIP Tracker ---

    @GetMapping("/sips")
    public ResponseEntity<List<SipTrackerResponse>> getAllSips(Authentication authentication) {
        return ResponseEntity.ok(planningService.getAllSipsForUser(authentication.getName()));
    }

    @PostMapping("/sips")
    public ResponseEntity<SipTrackerResponse> addSip(
            @RequestBody SipTrackerRequest request,
            Authentication authentication) {
        return ResponseEntity.ok(planningService.addSip(request, authentication.getName()));
    }

    @DeleteMapping("/sips/{id}")
    public ResponseEntity<Void> deleteSip(@PathVariable Long id, Authentication authentication) {
        planningService.deleteSip(id, authentication.getName());
        return ResponseEntity.ok().build();
    }

    // --- Retirement Calculator ---

    @PostMapping("/retirement")
    public ResponseEntity<RetirementResponse> calculateRetirement(
            @RequestBody RetirementRequest request,
            Authentication authentication) {
        return ResponseEntity.ok(planningService.calculateRetirement(request, authentication.getName()));
    }
}

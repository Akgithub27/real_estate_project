package com.realnest.controller;

import com.realnest.dto.PropertyDTO;
import com.realnest.service.JwtTokenProvider;
import com.realnest.service.PropertyService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/properties")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class AdminPropertyController {

    private final PropertyService propertyService;
    private final JwtTokenProvider jwtTokenProvider;

    @GetMapping("/pending")
    public ResponseEntity<Page<PropertyDTO>> getPendingProperties(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestHeader("Authorization") String token) {
        try {
            String actualToken = token.substring(7);
            String role = jwtTokenProvider.getRoleFromToken(actualToken);

            if (!"ADMIN".equals(role)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }

            Pageable pageable = PageRequest.of(page, size);
            Page<PropertyDTO> properties = propertyService.getPendingProperties(pageable);
            return ResponseEntity.ok(properties);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<PropertyDTO> approveProperty(
            @PathVariable Long id,
            @RequestHeader("Authorization") String token) {
        try {
            String actualToken = token.substring(7);
            String role = jwtTokenProvider.getRoleFromToken(actualToken);

            if (!"ADMIN".equals(role)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }

            PropertyDTO approvedProperty = propertyService.approveProperty(id);
            return ResponseEntity.ok(approvedProperty);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<PropertyDTO> rejectProperty(
            @PathVariable Long id,
            @RequestHeader("Authorization") String token) {
        try {
            String actualToken = token.substring(7);
            String role = jwtTokenProvider.getRoleFromToken(actualToken);

            if (!"ADMIN".equals(role)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }

            PropertyDTO rejectedProperty = propertyService.rejectProperty(id);
            return ResponseEntity.ok(rejectedProperty);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}

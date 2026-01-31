package com.realnest.controller;

import com.realnest.dto.PropertyDTO;
import com.realnest.service.JwtTokenProvider;
import com.realnest.service.PropertyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/properties")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class PropertyController {

    private final PropertyService propertyService;
    private final JwtTokenProvider jwtTokenProvider;

    @PostMapping
    public ResponseEntity<PropertyDTO> createProperty(
            @Valid @RequestBody PropertyDTO propertyDTO,
            @RequestHeader("Authorization") String token) {
        try {
            String actualToken = token.substring(7);
            Long userId = jwtTokenProvider.getUserIdFromToken(actualToken);
            PropertyDTO createdProperty = propertyService.createProperty(propertyDTO, userId);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdProperty);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<PropertyDTO> getPropertyById(@PathVariable Long id) {
        PropertyDTO property = propertyService.getPropertyById(id);
        return ResponseEntity.ok(property);
    }

    @GetMapping
    public ResponseEntity<Page<PropertyDTO>> getAllApprovedProperties(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<PropertyDTO> properties = propertyService.getAllApprovedProperties(pageable);
        return ResponseEntity.ok(properties);
    }

    @GetMapping("/user/my-properties")
    public ResponseEntity<List<PropertyDTO>> getUserProperties(
            @RequestHeader("Authorization") String token) {
        try {
            String actualToken = token.substring(7);
            Long userId = jwtTokenProvider.getUserIdFromToken(actualToken);
            List<PropertyDTO> properties = propertyService.getUserProperties(userId);
            return ResponseEntity.ok(properties);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @GetMapping("/search")
    public ResponseEntity<Page<PropertyDTO>> searchProperties(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<PropertyDTO> properties = propertyService.searchProperties(
                location, type, minPrice, maxPrice, keyword, pageable);
        return ResponseEntity.ok(properties);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PropertyDTO> updateProperty(
            @PathVariable Long id,
            @Valid @RequestBody PropertyDTO propertyDTO,
            @RequestHeader("Authorization") String token) {
        try {
            String actualToken = token.substring(7);
            Long userId = jwtTokenProvider.getUserIdFromToken(actualToken);
            PropertyDTO updatedProperty = propertyService.updateProperty(id, propertyDTO);
            return ResponseEntity.ok(updatedProperty);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProperty(
            @PathVariable Long id,
            @RequestHeader("Authorization") String token) {
        try {
            String actualToken = token.substring(7);
            jwtTokenProvider.getUserIdFromToken(actualToken);
            propertyService.deleteProperty(id);
            return ResponseEntity.noContent().build();
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}

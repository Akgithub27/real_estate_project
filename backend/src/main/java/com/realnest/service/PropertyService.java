package com.realnest.service;

import com.realnest.dto.PropertyDTO;
import com.realnest.entity.Property;
import com.realnest.exception.ResourceNotFoundException;
import com.realnest.repository.PropertyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class PropertyService {

    private final PropertyRepository propertyRepository;

    public PropertyDTO createProperty(PropertyDTO propertyDTO, Long ownerId) {
        Property property = new Property();
        property.setTitle(propertyDTO.getTitle());
        property.setDescription(propertyDTO.getDescription());
        property.setPrice(propertyDTO.getPrice());
        property.setType(propertyDTO.getType());
        property.setLocation(propertyDTO.getLocation());
        property.setOwnerId(ownerId);
        property.setPropertyType(propertyDTO.getPropertyType());
        property.setBedrooms(propertyDTO.getBedrooms());
        property.setBathrooms(propertyDTO.getBathrooms());
        property.setAreaSqft(propertyDTO.getAreaSqft());
        property.setAmenities(propertyDTO.getAmenities());
        property.setStatus("PENDING");
        property.setIsApproved(false);

        Property savedProperty = propertyRepository.save(property);
        return mapToDTO(savedProperty);
    }

    public PropertyDTO updateProperty(Long propertyId, PropertyDTO propertyDTO) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id: " + propertyId));

        if (propertyDTO.getTitle() != null) property.setTitle(propertyDTO.getTitle());
        if (propertyDTO.getDescription() != null) property.setDescription(propertyDTO.getDescription());
        if (propertyDTO.getPrice() != null) property.setPrice(propertyDTO.getPrice());
        if (propertyDTO.getType() != null) property.setType(propertyDTO.getType());
        if (propertyDTO.getLocation() != null) property.setLocation(propertyDTO.getLocation());
        if (propertyDTO.getPropertyType() != null) property.setPropertyType(propertyDTO.getPropertyType());
        if (propertyDTO.getBedrooms() != null) property.setBedrooms(propertyDTO.getBedrooms());
        if (propertyDTO.getBathrooms() != null) property.setBathrooms(propertyDTO.getBathrooms());
        if (propertyDTO.getAreaSqft() != null) property.setAreaSqft(propertyDTO.getAreaSqft());
        if (propertyDTO.getAmenities() != null) property.setAmenities(propertyDTO.getAmenities());

        property.setUpdatedAt(System.currentTimeMillis());
        Property updatedProperty = propertyRepository.save(property);
        return mapToDTO(updatedProperty);
    }

    public PropertyDTO getPropertyById(Long propertyId) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id: " + propertyId));
        return mapToDTO(property);
    }

    public Page<PropertyDTO> getAllApprovedProperties(Pageable pageable) {
        return propertyRepository.findByIsApprovedTrue(pageable)
                .map(this::mapToDTO);
    }

    public Page<PropertyDTO> getPendingProperties(Pageable pageable) {
        return propertyRepository.findByIsApprovedFalse(pageable)
                .map(this::mapToDTO);
    }

    public List<PropertyDTO> getUserProperties(Long userId) {
        return propertyRepository.findByOwnerId(userId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public Page<PropertyDTO> searchProperties(String location, String type, Double minPrice, Double maxPrice,
                                              String keyword, Pageable pageable) {
        return propertyRepository.searchProperties(location, type, minPrice, maxPrice, keyword, pageable)
                .map(this::mapToDTO);
    }

    public PropertyDTO approveProperty(Long propertyId) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id: " + propertyId));

        property.setIsApproved(true);
        property.setStatus("APPROVED");
        property.setUpdatedAt(System.currentTimeMillis());

        Property updatedProperty = propertyRepository.save(property);
        return mapToDTO(updatedProperty);
    }

    public PropertyDTO rejectProperty(Long propertyId) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id: " + propertyId));

        property.setIsApproved(false);
        property.setStatus("REJECTED");
        property.setUpdatedAt(System.currentTimeMillis());

        Property updatedProperty = propertyRepository.save(property);
        return mapToDTO(updatedProperty);
    }

    public void deleteProperty(Long propertyId) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id: " + propertyId));
        propertyRepository.delete(property);
    }

    private PropertyDTO mapToDTO(Property property) {
        PropertyDTO dto = new PropertyDTO();
        dto.setId(property.getId());
        dto.setTitle(property.getTitle());
        dto.setDescription(property.getDescription());
        dto.setPrice(property.getPrice());
        dto.setType(property.getType());
        dto.setLocation(property.getLocation());
        dto.setImageUrl(property.getImageUrl());
        dto.setOwnerId(property.getOwnerId());
        dto.setIsApproved(property.getIsApproved());
        dto.setStatus(property.getStatus());
        dto.setPropertyType(property.getPropertyType());
        dto.setBedrooms(property.getBedrooms());
        dto.setBathrooms(property.getBathrooms());
        dto.setAreaSqft(property.getAreaSqft());
        dto.setAmenities(property.getAmenities());
        dto.setDateListed(property.getDateListed());
        dto.setCreatedAt(property.getCreatedAt());
        dto.setUpdatedAt(property.getUpdatedAt());
        return dto;
    }
}

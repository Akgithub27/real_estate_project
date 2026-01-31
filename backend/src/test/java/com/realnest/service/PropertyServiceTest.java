package com.realnest.service;

import com.realnest.dto.PropertyDTO;
import com.realnest.entity.Property;
import com.realnest.repository.PropertyRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PropertyServiceTest {

    @Mock
    private PropertyRepository propertyRepository;

    @InjectMocks
    private PropertyService propertyService;

    private Property testProperty;
    private PropertyDTO testPropertyDTO;

    @BeforeEach
    void setUp() {
        testProperty = new Property();
        testProperty.setId(1L);
        testProperty.setTitle("Test Property");
        testProperty.setDescription("Test Description");
        testProperty.setPrice(100000.0);
        testProperty.setType("SALE");
        testProperty.setLocation("Test Location");
        testProperty.setOwnerId(1L);
        testProperty.setIsApproved(false);
        testProperty.setStatus("PENDING");

        testPropertyDTO = new PropertyDTO();
        testPropertyDTO.setTitle("Test Property");
        testPropertyDTO.setDescription("Test Description");
        testPropertyDTO.setPrice(100000.0);
        testPropertyDTO.setType("SALE");
        testPropertyDTO.setLocation("Test Location");
    }

    @Test
    void testCreateProperty() {
        when(propertyRepository.save(any(Property.class))).thenReturn(testProperty);

        PropertyDTO result = propertyService.createProperty(testPropertyDTO, 1L);

        assertNotNull(result);
        assertEquals("Test Property", result.getTitle());
        verify(propertyRepository, times(1)).save(any(Property.class));
    }

    @Test
    void testGetPropertyById() {
        when(propertyRepository.findById(1L)).thenReturn(Optional.of(testProperty));

        PropertyDTO result = propertyService.getPropertyById(1L);

        assertNotNull(result);
        assertEquals("Test Property", result.getTitle());
    }

    @Test
    void testApproveProperty() {
        when(propertyRepository.findById(1L)).thenReturn(Optional.of(testProperty));
        when(propertyRepository.save(any(Property.class))).thenReturn(testProperty);

        PropertyDTO result = propertyService.approveProperty(1L);

        assertNotNull(result);
        assertEquals("APPROVED", result.getStatus());
    }
}

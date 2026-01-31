package com.realnest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PropertyDTO {
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Description is required")
    private String description;

    @NotNull(message = "Price is required")
    private Double price;

    @NotBlank(message = "Type is required")
    private String type; // SALE or RENT

    @NotBlank(message = "Location is required")
    private String location;

    private String imageUrl;
    private Long ownerId;
    private Boolean isApproved;
    private String status;
    private String propertyType;
    private Integer bedrooms;
    private Integer bathrooms;
    private Double areaSqft;
    private String amenities;
    private Long dateListed;
    private Long createdAt;
    private Long updatedAt;
}

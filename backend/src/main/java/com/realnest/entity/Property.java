package com.realnest.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "properties")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title cannot be blank")
    @Column(nullable = false)
    private String title;

    @NotBlank(message = "Description cannot be blank")
    @Column(columnDefinition = "LONGTEXT", nullable = false)
    private String description;

    @NotNull(message = "Price cannot be null")
    @Column(nullable = false)
    private Double price;

    @NotBlank(message = "Type cannot be blank")
    @Column(nullable = false)
    private String type; // SALE or RENT

    @NotBlank(message = "Location cannot be blank")
    @Column(nullable = false)
    private String location;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "owner_id", nullable = false)
    private Long ownerId;

    @Column(name = "is_approved")
    private Boolean isApproved = false;

    @Column(name = "status")
    private String status = "PENDING"; // PENDING, APPROVED, REJECTED, SOLD, RENTED

    @Column(name = "property_type")
    private String propertyType; // Apartment, House, Land, etc.

    @Column(name = "bedrooms")
    private Integer bedrooms;

    @Column(name = "bathrooms")
    private Integer bathrooms;

    @Column(name = "area_sqft")
    private Double areaSqft;

    @Column(name = "amenities")
    private String amenities; // JSON format or comma-separated

    @Column(name = "date_listed")
    private Long dateListed = System.currentTimeMillis();

    @Column(name = "created_at")
    private Long createdAt = System.currentTimeMillis();

    @Column(name = "updated_at")
    private Long updatedAt = System.currentTimeMillis();
}

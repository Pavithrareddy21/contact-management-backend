package com.pavithra.contacts.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "contacts",
       uniqueConstraints = {
           @UniqueConstraint(columnNames = "primaryContactNumber")
       })
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "First name is required")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "First name must contain only letters and spaces")
    private String firstName;

    @Pattern(regexp = "^[A-Za-z ]*$", message = "Last name must contain only letters and spaces")
    private String lastName;

    @NotBlank(message = "Country code is required")
    @Pattern(regexp = "^\\+?[0-9]{1,4}$", message = "Country code must be 1-4 digits (e.g., +91)")
    private String countryCode;

    @NotBlank(message = "Primary contact number is required")
    @Pattern(
        regexp = "^[6-9][0-9]{9}$",
        message = "Primary number must be 10 digits and start with 6, 7, 8, or 9"
    )
    private String primaryContactNumber;

    @Pattern(
        regexp = "^(|[6-9][0-9]{9})$",
        message = "Secondary number must be valid and start with 6, 7, 8, or 9"
    )
    private String secondaryContactNumber;

    @Past(message = "Birth date must be in the past")
    private LocalDate birthDate;
}
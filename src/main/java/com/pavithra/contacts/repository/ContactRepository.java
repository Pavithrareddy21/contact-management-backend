package com.pavithra.contacts.repository;

import com.pavithra.contacts.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface ContactRepository extends JpaRepository<Contact, Long> {

    Optional<Contact> findByPrimaryContactNumber(String number);

    List<Contact> findByFirstNameContainingIgnoreCase(String name);

    List<Contact> findByPrimaryContactNumberContaining(String number);
}